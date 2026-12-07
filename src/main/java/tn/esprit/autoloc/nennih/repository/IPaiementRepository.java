package tn.esprit.autoloc.nennih.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Paiement;

public interface IPaiementRepository extends JpaRepository<Paiement, Long> {
}
