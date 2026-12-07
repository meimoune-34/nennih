# Couche Repository — AutoLoc

## Choix des interfaces

| Interface | Étend | Justification |
|---|---|---|
| IContratRepository | JpaRepository<Contrat, Long> | CRUD complet, findAll renvoie une List, saveAndFlush disponible. |
| IPaiementRepository | JpaRepository<Paiement, Long> | Lecture des paiements ; leur création/suppression passe par le Contrat (cascade ALL + orphanRemoval). |
| IAgenceRepository | JpaRepository<Agence, Long> | CRUD complet des agences, listes, tri et pagination. |
| IEmployeRepository | JpaRepository<Employe, Long> | CRUD complet des employés, listes, tri et pagination. |
| IVehiculeRepository | JpaRepository<Vehicule, Long> | CRUD de la flotte ; pagination utile pour lister de nombreux véhicules. |
| IEquipementRepository | JpaRepository<Equipement, Long> | CRUD des équipements partagés entre véhicules. |
| IClientRepository | JpaRepository<Client, Long> | CRUD complet des clients, listes, tri et pagination. |
| IReservationRepository | JpaRepository<Reservation, Long> | CRUD des réservations ; tri par date et pagination utiles. |
| IMaintenanceRepository | JpaRepository<Maintenance, Long> | CRUD de l'historique de maintenance des véhicules. |

## Anomalies SonarQube for IDE

| Anomalie SonarQube for IDE | Règle / explication | Correction apportée |
|---|---|---|
| à compléter | à compléter | à compléter |
| à compléter | à compléter | à compléter |
| à compléter | à compléter | à compléter |