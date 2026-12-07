package tn.esprit.autoloc.nennih.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Equipement;

public interface IEquipementRepository extends JpaRepository<Equipement, Long> {
}
