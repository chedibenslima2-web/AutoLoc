package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class KeywordServiceImpl implements IKeywordService {
    private final IContratRepository contrats;
    private final IReservationRepository reservations;
    private final IAgenceRepository agences;

    @Override
    public List<Contrat> contratsParClient(String nom, String prenom) {
        return contrats.findByReservation_Client_NomAndReservation_Client_Prenom(nom, prenom);
    }

    @Override
    public List<Reservation> reservationsParClientVehicule(Long clientId, Long vehiculeId, LocalDate debut, LocalDate fin) {
        return reservations.findByClient_IdClientAndVehicule_IdVehiculeAndDateFinBetweenOrderByDateFinDesc(clientId, vehiculeId, debut, fin);
    }

    @Override
    public List<Agence> agencesParMontant(BigDecimal montant) {
        return agences.findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(montant);
    }
}
