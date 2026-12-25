package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
    java.util.List<Agence> findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(java.math.BigDecimal montant);
}