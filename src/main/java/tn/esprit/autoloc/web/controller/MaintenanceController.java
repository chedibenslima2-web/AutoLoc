package tn.esprit.autoloc.web.controller;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

@RestController
@RequestMapping("/maintenances")
@Tag(name = "Maintenance")
public class MaintenanceController {
    private final IMaintenanceService service;
    public MaintenanceController(IMaintenanceService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lister Maintenance")
    @ApiResponse(responseCode = "200", description = "Liste")
    public List<Maintenance> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Trouver Maintenance")

        @ApiResponse(responseCode = "200", description = "Trouve") @ApiResponse(responseCode = "404", description = "Introuvable")

    public Maintenance findById(
        @Parameter(description = "Identifiant") @PathVariable("id") Long id) {
        return service.findById(id);
    }

    // WRITE
    @PostMapping
    @Operation(summary = "Creer Maintenance")
    @ApiResponse(responseCode = "201", description = "Cree") @ApiResponse(responseCode = "400", description = "Requete invalide")
    @ResponseStatus(HttpStatus.CREATED)
    public Maintenance create(@RequestBody Maintenance body) { return service.create(body); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier Maintenance")
    @ApiResponse(responseCode = "200", description = "Modifie") @ApiResponse(responseCode = "400", description = "Requete invalide") @ApiResponse(responseCode = "404", description = "Introuvable")
    public Maintenance update(@PathVariable("id") Long id, @RequestBody Maintenance body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer Maintenance")
    @ApiResponse(responseCode = "204", description = "Supprime") @ApiResponse(responseCode = "404", description = "Introuvable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) { service.deleteById(id); }
}
