package tn.esprit.autoloc.nennih.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {
}
