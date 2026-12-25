package tn.esprit.autoloc.web.controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.service.IKeywordService;

@RestController
@RequestMapping("/keywords")
@RequiredArgsConstructor
@Tag(name = "Atelier 6 - Keywords")
public class KeywordController {
    private final IKeywordService service;

    @GetMapping("/contrats")
    @Operation(summary = "Contrats par nom et prenom du client")
    public List<Contrat> contrats(@RequestParam("nom") String nom, @RequestParam("prenom") String prenom) {
        return service.contratsParClient(nom, prenom);
    }

    @GetMapping("/reservations")
    @Operation(summary = "Reservations par client, vehicule et intervalle de date de fin")
    public List<Reservation> reservations(@RequestParam("clientId") Long clientId, @RequestParam("vehiculeId") Long vehiculeId, @RequestParam("debut") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut, @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return service.reservationsParClientVehicule(clientId, vehiculeId, debut, fin);
    }

    @GetMapping("/agences")
    @Operation(summary = "Agences avec un contrat superieur au montant")
    public List<Agence> agences(@RequestParam("montant") BigDecimal montant) {
        return service.agencesParMontant(montant);
    }
}
