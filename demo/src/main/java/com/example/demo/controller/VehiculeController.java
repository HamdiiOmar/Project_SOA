package com.example.demo.controller;

import com.example.demo.dto.VehiculeAutoMapper;
import com.example.demo.dto.VehiculeDTO;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final VehiculeAutoMapper vehiculeMapper;

    public VehiculeController(IVehiculeService vehiculeService, VehiculeAutoMapper vehiculeMapper) {
        this.vehiculeService = vehiculeService;
        this.vehiculeMapper = vehiculeMapper;
    }

    @GetMapping
    public List<VehiculeDTO> getAll() {
        return vehiculeService.findAll().stream().map(vehiculeMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public VehiculeDTO getVehicule(@PathVariable Long id) {
        return vehiculeMapper.toDto(vehiculeService.findById(id));
    }

    @PostMapping
    public VehiculeDTO add(@RequestBody VehiculeDTO vehicule) {
        return vehiculeMapper.toDto(vehiculeService.create(vehiculeMapper.toEntity(vehicule)));
    }

    @PutMapping("/{id}")
    public VehiculeDTO update(@PathVariable Long id, @RequestBody VehiculeDTO vehicule) {
        return vehiculeMapper.toDto(vehiculeService.update(id, vehiculeMapper.toEntity(vehicule)));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Affecte un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté, véhicule renvoyé avec ses équipements"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Opération refusée par une règle de gestion")
    })
    @PostMapping("/{id}/equipements/{equipementId}")
    public Vehicule affecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.affecterEquipement(id, equipementId);
    }

    @Operation(summary = "Retire un équipement d'un véhicule (l'équipement n'est pas supprimé)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement retiré"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Opération refusée par une règle de gestion")
    })
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public Vehicule desaffecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.desaffecterEquipement(id, equipementId);
    }

    @Operation(summary = "Crée un véhicule et l'affecte à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé et affecté"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable")
    })
    @PostMapping("/addVehiculeAndAssignToAgence/{agenceId}")
    public ResponseEntity<Vehicule> addVehiculeAndAssignToAgence(@PathVariable Long agenceId,
            @RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.addVehiculeAndAssignToAgence(vehicule, agenceId));
    }

    @Operation(summary = "Liste les équipements d'un véhicule")
    @GetMapping("/{id}/equipements")
    public List<Equipement> findEquipements(@PathVariable Long id) {
        return vehiculeService.findEquipements(id);
    }

    @Operation(summary = "Retire l'agence d'un véhicule")
    @PutMapping("/{id}/agence")
    public Vehicule retirerAgence(@PathVariable Long id) {
        return vehiculeService.retirerAgence(id);
    }

    @Operation(summary = "Retire un équipement d'un véhicule (l'équipement est conservé)")
    @PutMapping("/{id}/equipements/{equipementId}/retirer")
    public Vehicule retirerEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.desaffecterEquipement(id, equipementId);
    }

    @Operation(summary = "Lit un véhicule sous forme de DTO")
    @GetMapping("/getDto/{idVehicule}")
    public VehiculeDTO getVehiculeDTO(@PathVariable Long idVehicule) {
        return vehiculeService.getVehiculeDTO(idVehicule);
    }

    @Operation(summary = "Liste les véhicules d'une catégorie")
    @GetMapping("/getVehiculeCategorie/{categorie}")
    public List<Vehicule> getVehiculeCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesCategorie(categorie);
    }

    @Operation(summary = "Liste les véhicules d'une catégorie dont le tarif est entre min et max")
    @GetMapping("/getCategorieTarif/{categorie}/{min}/{max}")
    public List<Vehicule> getCategorieTarif(@PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.getVehiculesCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Operation(summary = "Liste les véhicules réservés par un client, selon son e-mail")
    @GetMapping("/reservesParClient/{email}")
    public List<Vehicule> getVehiculesReservesParClient(@PathVariable String email) {
        return vehiculeService.findVehiculesReservesParEmailClient(email);
    }
}
