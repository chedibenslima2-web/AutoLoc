package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    java.util.List<Contrat> findByReservation_Client_NomAndReservation_Client_Prenom(String nom, String prenom);
}