package tn.esprit.autoloc.nennih.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
}
