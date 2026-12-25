# Stratégie de fetch et de cascade — Atelier 2

| Association | Fetch | Cascade | Justification |
|---|---|---|---|
| Contrat → Paiement | LAZY | ALL + orphanRemoval | Un paiement est rattaché à son contrat ; supprimer le contrat ou retirer le paiement de sa collection supprime ce paiement. |
| Agence → Véhicule | LAZY | Aucune | Un véhicule survit à son agence ; il ne doit pas être supprimé par cascade. |
| Agence → Employé | LAZY | Aucune | Le cycle de vie de l'employé n'est pas propagé depuis l'agence. |
| Véhicule ↔ Équipement | LAZY | Aucune | Les équipements sont partagés par plusieurs véhicules et ne doivent pas être supprimés par cascade. |
| Client → Réservation | LAZY | PERSIST | La persistance d'un client peut créer ses nouvelles réservations sans propager leur suppression. |
| Réservation → Véhicule | LAZY | Aucune | Le véhicule existe indépendamment de la réservation et peut être réutilisé. |
| Réservation ↔ Contrat | LAZY | ALL côté Réservation | Le contrat est lié au cycle de vie de sa réservation. |
| Véhicule → Maintenance | LAZY | PERSIST | La persistance du véhicule peut créer ses maintenances, sans propager la suppression. |

Le choix LAZY pour ces associations vise à différer leur chargement jusqu'à leur utilisation, plutôt que de charger systématiquement les objets liés avec l'entité. Il évite notamment de charger les collections de paiements, véhicules, employés, équipements, réservations ou maintenances lorsqu'elles ne sont pas nécessaires.