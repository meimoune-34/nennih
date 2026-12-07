package tn.esprit.autoloc.nennih.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.nennih.domain.Reservation;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
}
