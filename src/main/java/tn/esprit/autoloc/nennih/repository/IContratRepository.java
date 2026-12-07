
package tn.esprit.autoloc.nennih.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
}