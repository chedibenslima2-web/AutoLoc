package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.*;

public interface IKeywordService {
    List<Contrat> contratsParClient(String nom, String prenom);
    List<Reservation> reservationsParClientVehicule(Long clientId, Long vehiculeId, LocalDate debut, LocalDate fin);
    List<Agence> agencesParMontant(BigDecimal montant);
}
