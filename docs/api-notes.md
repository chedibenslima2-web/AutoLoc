# Atelier 5 - API REST

## A. Endpoints (codes prevus)
| Controleur | Verbe et route | Service | Succes | Erreurs |
|---|---|---|---|---|
| AgenceController | GET /api/agences | findAll | 200 | - |
| AgenceController | GET /api/agences/{id} | findById | 200 | 404 |
| AgenceController | POST /api/agences | create | 201 | 400 |
| AgenceController | PUT /api/agences/{id} | update | 200 | 400, 404 |
| AgenceController | DELETE /api/agences/{id} | deleteById | 204 | 404 |
| ClientController | GET /api/clients | findAll | 200 | - |
| ClientController | GET /api/clients/{id} | findById | 200 | 404 |
| ClientController | POST /api/clients | create | 201 | 400 |
| ClientController | PUT /api/clients/{id} | update | 200 | 400, 404 |
| ClientController | DELETE /api/clients/{id} | deleteById | 204 | 404 |
| ContratController | GET /api/contrats | findAll | 200 | - |
| ContratController | GET /api/contrats/{id} | findById | 200 | 404 |
| ContratController | POST /api/contrats | create | 201 | 400 |
| ContratController | PUT /api/contrats/{id} | update | 200 | 400, 404 |
| ContratController | DELETE /api/contrats/{id} | deleteById | 204 | 404 |
| EmployeController | GET /api/employes | findAll | 200 | - |
| EmployeController | GET /api/employes/{id} | findById | 200 | 404 |
| EmployeController | POST /api/employes | create | 201 | 400 |
| EmployeController | PUT /api/employes/{id} | update | 200 | 400, 404 |
| EmployeController | DELETE /api/employes/{id} | deleteById | 204 | 404 |
| EquipementController | GET /api/equipements | findAll | 200 | - |
| EquipementController | GET /api/equipements/{id} | findById | 200 | 404 |
| EquipementController | POST /api/equipements | create | 201 | 400 |
| EquipementController | PUT /api/equipements/{id} | update | 200 | 400, 404 |
| EquipementController | DELETE /api/equipements/{id} | deleteById | 204 | 404 |
| MaintenanceController | GET /api/maintenances | findAll | 200 | - |
| MaintenanceController | GET /api/maintenances/{id} | findById | 200 | 404 |
| MaintenanceController | POST /api/maintenances | create | 201 | 400 |
| MaintenanceController | PUT /api/maintenances/{id} | update | 200 | 400, 404 |
| MaintenanceController | DELETE /api/maintenances/{id} | deleteById | 204 | 404 |
| PaiementController | GET /api/paiements | findAll | 200 | - |
| PaiementController | GET /api/paiements/{id} | findById | 200 | 404 |
| ReservationController | GET /api/reservations | findAll | 200 | - |
| ReservationController | GET /api/reservations/{id} | findById | 200 | 404 |
| ReservationController | POST /api/reservations | create | 201 | 400 |
| ReservationController | PUT /api/reservations/{id} | update | 200 | 400, 404 |
| ReservationController | DELETE /api/reservations/{id} | deleteById | 204 | 404 |
| VehiculeController | GET /api/vehicules | findAll | 200 | - |
| VehiculeController | GET /api/vehicules/{id} | findById | 200 | 404 |
| VehiculeController | POST /api/vehicules | create | 201 | 400 |
| VehiculeController | PUT /api/vehicules/{id} | update | 200 | 400, 404 |
| VehiculeController | DELETE /api/vehicules/{id} | deleteById | 204 | 404 |

## B. Annotations Jackson

- Contrat.paiements : @JsonManagedReference ; Paiement.contrat : @JsonBackReference.
- @JsonIgnore sur Agence.vehicules/employes, Client.reservations, Equipement.vehicules, Reservation.contrat et Vehicule.maintenances évite les cycles. Reservation.client reste inscriptible.
- La paire managed/back restaure le lien parent à la désérialisation ; @JsonIgnore exclut la propriété dans les deux sens.
## C. Postman et Swagger
Postman envoie les requêtes et vérifie les réponses : POST contrat avec paiement imbriqué a renvoyé 201, puis DELETE 204.
Swagger UI documente et teste les routes : GET /api/vehicules via Try it out a renvoyé 200.

## D. SonarQube for IDE
Analyse de web.controller : 50 issues avant correction. Deux occurrences de la regle sur les annotations repetables ont été relevees dans AgenceController et ClientController : @ApiResponses y était redondant. Correction : utiliser directement les annotations @ApiResponse. Compilation Maven reussie.
Sonar signale aussi les entites JPA en parametres Web. Ce risque reste ouvert ; des DTO isoleraient le contrat API du modele persistant.

## E. Questions de revision
1. DispatcherServlet choisit le controleur selon le chemin et le verbe HTTP des mappings.
2. L'interface du service reduit le couplage et facilite le remplacement ou un test.
3. 201 : creation ; 204 : suppression sans corps ; 404 : introuvable.
4. Paiement est cree par cascade avec le contrat ; POST /paiements renvoie 405.
5. Les entites JPA exposent des champs et des liens LAZY. Jackson coupe les cycles ; des DTO isolent mieux l'API.

## F. Verifications locales
- CRUD de chaque ressource modifiable teste avec des donnees fictives; paiement en lecture seule. POST paiement: 405, contrat invalide: 400, id absent: 404.
- Maven test: 1 test de contexte reussi avant le correctif JSON; compilation reussie apres. GET reservation avec client: 200 apres exclusion des proprietes proxy Hibernate. Donnees de test supprimees.
