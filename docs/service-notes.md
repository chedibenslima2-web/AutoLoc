# Atelier 4 — IoC, DI et couche Service

## A. Injection par constructeur et par attribut

| Critère | Constructeur | Attribut |
| --- | --- | --- |
| Dépendance | Visible et requise à la construction | Masquée, injectée après construction |
| Immutabilité | Champ final possible | Champ non final |
| Hors conteneur | Dépendance fournie explicitement | Injection manuelle nécessaire |
| Sonar | Préférée | S6813 : éviter l'injection par attribut |

Lombok @RequiredArgsConstructor génère le constructeur des champs final. Spring injecte le repository par son interface. L'injection par attribut a aussi démarré l'application, mais Sonar l'a signalée ; le constructeur a été restauré.

## B. Services et dépendances

Les neuf implémentations sont des beans @Service. Leur repository, typé par son interface, est injecté par constructeur grâce à @RequiredArgsConstructor et déclaré final. Ce choix rend la dépendance obligatoire, explicite et facilement remplaçable dans un test ; les services restent sans état.

| Service | Dépendance | Opérations |
| --- | --- | --- |
| AgenceServiceImpl | AgenceRepository | CRUD |
| ClientServiceImpl | ClientRepository | CRUD |
| EmployeServiceImpl | EmployeRepository | CRUD |
| EquipementServiceImpl | EquipementRepository | CRUD |
| VehiculeServiceImpl | VehiculeRepository | CRUD |
| ReservationServiceImpl | ReservationRepository | CRUD |
| ContratServiceImpl | ContratRepository | CRUD |
| MaintenanceServiceImpl | MaintenanceRepository | CRUD |
| PaiementServiceImpl | PaiementRepository | Lecture : findById, findAll |

Les validations utilisent les champs réellement présents dans les entités. Equipement n'a pas de quantité et Maintenance n'a pas de coût dans ce modèle ; leurs règles ne peuvent donc pas valider ces attributs absents.

## C. Diagnostic des erreurs de l'étape 3

1. Bean IContratService introuvable : NoSuchBeanDefinitionException ou UnsatisfiedDependencyException lors de la création de ContratController. Vérifier @Service sur ContratServiceImpl et que son package est couvert par le component scan.
2. Deux beans candidats (emailNotificateur et smsNotificateur) : NoUniqueBeanDefinitionException, souvent enveloppée dans UnsatisfiedDependencyException pour NotificationController. Choisir un bean avec @Qualifier sur le paramètre du constructeur ou désigner un défaut avec @Primary.
3. Cycle clientServiceImpl ↔ reservationServiceImpl : BeanCurrentlyInCreationException, souvent enveloppée dans UnsatisfiedDependencyException. Les constructeurs attendent chacun l'autre bean. Casser la dépendance réciproque ou extraire l'orchestration dans un troisième composant.
## D. Analyse SonarQube for IDE

- java:S6813, ContratServiceImpl : l'injection par attribut masque la dépendance et empêche le champ final. Signalement observé pendant l'essai @Autowired ; correction : restaurer @RequiredArgsConstructor et le repository final.
- java:S112, ContratServiceImpl.findById : une RuntimeException générique lancée explicitement a été signalée durant l'expérience. Elle ne décrit pas le cas d'absence ; correction : rétablir ResourceNotFoundException avec la ressource et l'identifiant.
- java:S1128, Maintenance.java et Reservation.java : un rapport antérieur a signalé deux imports java.math.BigDecimal inutilisés dans le modèle. Ils ont été retirés ; un import sans usage ajoute du bruit. Ces deux constats concernent les entités, pas le package service.
Après restauration, le dernier rapport d'analyse de tous les fichiers ne montre aucun signalement.
## E. Questions de compréhension

1. Le contrôleur n'écrit pas new ContratServiceImpl. Spring découvre @Service, construit le bean et fournit ContratRepository au constructeur généré par Lombok.
2. Le contrôleur dépend de IContratService plutôt que de l'implémentation : cela réduit le couplage et permet de substituer une autre implémentation ou un double de test.
3. Un singleton est partagé entre requêtes et doit rester sans état propre à une requête. Un champ mutable clientCourant pourrait être remplacé par une requête concurrente et servir le mauvais client.
4. Charger l'existant avant save vérifie sa présence et permet de ne copier que les champs modifiables, sans écraser l'identifiant ou les associations protégées avec une instance partielle.
5. @Component marque une classe découverte par scan ; @Bean déclare un objet produit par une méthode de configuration. @Primary indique le candidat par défaut ; @Qualifier choisit un bean précis. IPaiementService ne propose que findById et findAll, conformément à la lecture seule demandée.