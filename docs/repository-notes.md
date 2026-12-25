# Atelier 3 — Spring Data JPA & Repository

## Choix des interfaces

La première étape utilise CrudRepository pour Contrat et Long dans IContratRepository : le démarrage détecte une interface JPA.

Les neuf interfaces utilisent JpaRepository : CRUD, tri et pagination. Le redémarrage détecte neuf interfaces JPA.

| Repository | Entité | ID | Interface |
| --- | --- | --- | --- |
| IAgenceRepository | Agence | Long | JpaRepository |
| IClientRepository | Client | Long | JpaRepository |
| IContratRepository | Contrat | Long | JpaRepository |
| IEmployeRepository | Employe | Long | JpaRepository |
| IEquipementRepository | Equipement | Long | JpaRepository |
| IMaintenanceRepository | Maintenance | Long | JpaRepository |
| IPaiementRepository | Paiement | Long | JpaRepository |
| IReservationRepository | Reservation | Long | JpaRepository |
| IVehiculeRepository | Vehicule | Long | JpaRepository |

Les suppressions en lot contournent cascade et orphanRemoval. Pour les paiements, le code métier doit passer par Contrat.

## Analyse SonarQube for IDE

Rapport initial : 7 anomalies dans 5 fichiers, règle java:S1128 (imports inutilisés).

Corrections apportées :
- Client.java : suppression de l'import inutilisé java.math.BigDecimal.
- Employe.java : suppression des imports inutilisés java.math.BigDecimal et java.time.LocalDate.
- Equipement.java : suppression des imports inutilisés java.math.BigDecimal et java.time.LocalDate.
- Maintenance.java : suppression de l'import inutilisé java.math.BigDecimal.
- Reservation.java : suppression de l'import inutilisé java.math.BigDecimal.

Nouvelle analyse du projet : aucune anomalie affichée par SonarQube for IDE.