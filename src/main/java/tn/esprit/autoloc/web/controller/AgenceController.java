package tn.esprit.autoloc.web.controller;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.*;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;

@RestController
@RequestMapping("/agences")
@Tag(name = "Agence")
public class AgenceController {
    private final IAgenceService service;
    public AgenceController(IAgenceService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lister Agence")
    @ApiResponse(responseCode = "200", description = "Liste")
    public List<Agence> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Trouver Agence")

        @ApiResponse(responseCode = "200", description = "Trouve") @ApiResponse(responseCode = "404", description = "Introuvable")

    public Agence findById(
        @Parameter(description = "Identifiant") @PathVariable("id") Long id) {
        return service.findById(id);
    }

    // WRITE
    @PostMapping
    @Operation(summary = "Creer Agence")
    @ApiResponse(responseCode = "201", description = "Cree") @ApiResponse(responseCode = "400", description = "Requete invalide")
    @ResponseStatus(HttpStatus.CREATED)
    public Agence create(@RequestBody Agence body) { return service.create(body); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier Agence")
    @ApiResponse(responseCode = "200", description = "Modifie") @ApiResponse(responseCode = "400", description = "Requete invalide") @ApiResponse(responseCode = "404", description = "Introuvable")
    public Agence update(@PathVariable("id") Long id, @RequestBody Agence body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer Agence")
    @ApiResponse(responseCode = "204", description = "Supprime") @ApiResponse(responseCode = "404", description = "Introuvable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) { service.deleteById(id); }
}
