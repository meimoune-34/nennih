# Stratégie de Fetch et de Cascade — AutoLoc

| Association | Fetch | Cascade | Justification |
|---|---|---|---|
| Contrat → Paiement | LAZY | ALL + orphanRemoval | Un paiement n'existe que rattaché à son contrat ; supprimer le contrat supprime ses paiements, et retirer un paiement de la liste le supprime en base. |
| Agence → Vehicule | LAZY | Aucune | Un véhicule survit à la suppression de son agence (il peut être réaffecté). LAZY évite de charger toute la flotte à chaque lecture d'agence. |
| Agence → Employe | LAZY | Aucune | Un employé existe indépendamment de son agence (mutation possible). LAZY évite de charger tout le personnel inutilement. |
| Vehicule ↔ Equipement | LAZY | Aucune | Les équipements (GPS, siège bébé…) sont partagés entre plusieurs véhicules : supprimer un véhicule ne doit pas supprimer un équipement. Un Set évite les doublons. |
| Client → Reservation | LAZY | PERSIST | Enregistrer un client avec ses nouvelles réservations les enregistre aussi. Pas de REMOVE : on conserve l'historique des réservations. |
| Reservation → Vehicule | LAZY | Aucune | Le véhicule existe indépendamment de la réservation ; il ne doit être ni créé ni supprimé avec elle. |
| Reservation ↔ Contrat | LAZY | ALL (côté Reservation) | Le contrat est issu de la réservation et n'a pas de sens sans elle : son cycle de vie suit celui de la réservation. |
| Vehicule → Maintenance | LAZY | PERSIST | Enregistrer un véhicule avec de nouvelles maintenances les enregistre aussi. Pas de REMOVE : l'historique de maintenance est conservé. |