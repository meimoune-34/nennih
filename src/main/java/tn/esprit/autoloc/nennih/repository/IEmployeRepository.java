package tn.esprit.autoloc.nennih.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Employe;

public interface IEmployeRepository extends JpaRepository<Employe, Long> {
}
