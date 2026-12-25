package tn.esprit.autoloc.web.controller;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.*;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.service.IReservationService;

@RestController
@RequestMapping("/reservations")
@Tag(name = "Reservation")
public class ReservationController {
    private final IReservationService service;
    public ReservationController(IReservationService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lister Reservation")
    @ApiResponse(responseCode = "200", description = "Liste")
    public List<Reservation> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Trouver Reservation")

        @ApiResponse(responseCode = "200", description = "Trouve") @ApiResponse(responseCode = "404", description = "Introuvable")

    public Reservation findById(
        @Parameter(description = "Identifiant") @PathVariable("id") Long id) {
        return service.findById(id);
    }

    // WRITE
    @PostMapping
    @Operation(summary = "Creer Reservation")
    @ApiResponse(responseCode = "201", description = "Cree") @ApiResponse(responseCode = "400", description = "Requete invalide")
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation create(@RequestBody Reservation body) { return service.create(body); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier Reservation")
    @ApiResponse(responseCode = "200", description = "Modifie") @ApiResponse(responseCode = "400", description = "Requete invalide") @ApiResponse(responseCode = "404", description = "Introuvable")
    public Reservation update(@PathVariable("id") Long id, @RequestBody Reservation body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer Reservation")
    @ApiResponse(responseCode = "204", description = "Supprime") @ApiResponse(responseCode = "404", description = "Introuvable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) { service.deleteById(id); }
}
