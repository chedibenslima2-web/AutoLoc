package tn.esprit.autoloc.web.controller;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.*;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

@RestController
@RequestMapping("/contrats")
@Tag(name = "Contrat")
public class ContratController {
    private final IContratService service;
    public ContratController(IContratService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lister Contrat")
    @ApiResponse(responseCode = "200", description = "Liste")
    public List<Contrat> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Trouver Contrat")

        @ApiResponse(responseCode = "200", description = "Trouve") @ApiResponse(responseCode = "404", description = "Introuvable")

    public Contrat findById(
        @Parameter(description = "Identifiant") @PathVariable("id") Long id) {
        return service.findById(id);
    }

    // WRITE
    @PostMapping
    @Operation(summary = "Creer Contrat")
    @ApiResponse(responseCode = "201", description = "Cree") @ApiResponse(responseCode = "400", description = "Requete invalide")
    @ResponseStatus(HttpStatus.CREATED)
    public Contrat create(@RequestBody Contrat body) { return service.create(body); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier Contrat")
    @ApiResponse(responseCode = "200", description = "Modifie") @ApiResponse(responseCode = "400", description = "Requete invalide") @ApiResponse(responseCode = "404", description = "Introuvable")
    public Contrat update(@PathVariable("id") Long id, @RequestBody Contrat body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer Contrat")
    @ApiResponse(responseCode = "204", description = "Supprime") @ApiResponse(responseCode = "404", description = "Introuvable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) { service.deleteById(id); }
}
