package tn.esprit.autoloc.web.controller;
import java.util.List;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.*;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.service.IEmployeService;

@RestController
@RequestMapping("/employes")
@Tag(name = "Employe")
public class EmployeController {
    private final IEmployeService service;
    public EmployeController(IEmployeService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Lister Employe")
    @ApiResponse(responseCode = "200", description = "Liste")
    public List<Employe> findAll() { return service.findAll(); }

    @GetMapping("/{id}")
    @Operation(summary = "Trouver Employe")

        @ApiResponse(responseCode = "200", description = "Trouve") @ApiResponse(responseCode = "404", description = "Introuvable")

    public Employe findById(
        @Parameter(description = "Identifiant") @PathVariable("id") Long id) {
        return service.findById(id);
    }

    // WRITE
    @PostMapping
    @Operation(summary = "Creer Employe")
    @ApiResponse(responseCode = "201", description = "Cree") @ApiResponse(responseCode = "400", description = "Requete invalide")
    @ResponseStatus(HttpStatus.CREATED)
    public Employe create(@RequestBody Employe body) { return service.create(body); }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier Employe")
    @ApiResponse(responseCode = "200", description = "Modifie") @ApiResponse(responseCode = "400", description = "Requete invalide") @ApiResponse(responseCode = "404", description = "Introuvable")
    public Employe update(@PathVariable("id") Long id, @RequestBody Employe body) { return service.update(id, body); }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer Employe")
    @ApiResponse(responseCode = "204", description = "Supprime") @ApiResponse(responseCode = "404", description = "Introuvable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) { service.deleteById(id); }
}
