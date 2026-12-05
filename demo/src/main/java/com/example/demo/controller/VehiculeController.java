package com.example.demo.controller;

import com.example.demo.dto.NbVehiculesAgenceDTO;
import com.example.demo.dto.VehiculeRequestDTO;
import com.example.demo.dto.VehiculeResponseDTO;
import com.example.demo.dto.VehiculeResumeDTO;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import com.example.demo.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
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

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @Operation(summary = "Liste les véhicules (format résumé)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Lit un véhicule avec le nom de son agence et les libellés de ses équipements")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Crée un véhicule (statut DISPONIBLE) dans une agence existante")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "409", description = "Immatriculation déjà utilisée")
    })
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @Operation(summary = "Modifie un véhicule (le statut est conservé)")
    @PutMapping("/{id}")
    public VehiculeResponseDTO update(@PathVariable Long id, @Valid @RequestBody VehiculeRequestDTO dto) {
        return vehiculeService.update(id, dto);
    }

    @Operation(summary = "Supprime un véhicule")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Affecte un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté, véhicule renvoyé avec ses équipements"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Opération refusée par une règle de gestion")
    })
    @PostMapping("/{id}/equipements/{equipementId}")
    public VehiculeResponseDTO affecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.affecterEquipement(id, equipementId);
    }

    @Operation(summary = "Retire un équipement d'un véhicule (l'équipement n'est pas supprimé)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement retiré"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Opération refusée par une règle de gestion")
    })
    @DeleteMapping("/{id}/equipements/{equipementId}")
    public VehiculeResponseDTO desaffecterEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.desaffecterEquipement(id, equipementId);
    }

    @Operation(summary = "Crée un véhicule avec ses nouveaux équipements et l'affecte à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé et affecté"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable")
    })
    @PostMapping("/addVehiculeAndAssignToAgence/{agenceId}")
    public ResponseEntity<VehiculeResponseDTO> addVehiculeAndAssignToAgence(@PathVariable Long agenceId,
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
    public VehiculeResponseDTO retirerAgence(@PathVariable Long id) {
        return vehiculeService.retirerAgence(id);
    }

    @Operation(summary = "Retire un équipement d'un véhicule (l'équipement est conservé)")
    @PutMapping("/{id}/equipements/{equipementId}/retirer")
    public VehiculeResponseDTO retirerEquipement(@PathVariable Long id, @PathVariable Long equipementId) {
        return vehiculeService.desaffecterEquipement(id, equipementId);
    }

    @Operation(summary = "Liste les véhicules d'une catégorie")
    @GetMapping("/getVehiculeCategorie/{categorie}")
    public List<VehiculeResumeDTO> getVehiculeCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesCategorie(categorie);
    }

    @Operation(summary = "Liste les véhicules d'une catégorie dont le tarif est entre min et max")
    @GetMapping("/getCategorieTarif/{categorie}/{min}/{max}")
    public List<VehiculeResumeDTO> getCategorieTarif(@PathVariable CategorieVehicule categorie,
            @PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.getVehiculesCategorieAndTarifJournalierBetween(categorie, min, max);
    }

    @Operation(summary = "Liste les véhicules réservés par un client, selon son e-mail")
    @GetMapping("/reservesParClient/{email}")
    public List<VehiculeResumeDTO> getVehiculesReservesParClient(@PathVariable String email) {
        return vehiculeService.findVehiculesReservesParEmailClient(email);
    }

    // ===== Keywords K1 à K10 =====

    @Operation(summary = "K1 — véhicules d'une marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "K2 — véhicules d'une catégorie et d'un statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 — tarif entre min et max, trié par tarif croissant")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifEntre(min, max);
    }

    @Operation(summary = "K4 — modèle contenant un mot-clé (casse ignorée)")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContenant(motCle);
    }

    @Operation(summary = "K5 — véhicules d'une liste de catégories (ex. SUV,BERLINE)")
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @Operation(summary = "K6 — une immatriculation existe-t-elle déjà ?")
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean existeImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existeImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 — nombre de véhicules dans un statut")
    @GetMapping("/recherche/nombre/{statut}")
    public long compterParStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.compterParStatut(statut);
    }

    @Operation(summary = "K8 — les 3 véhicules les moins chers")
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> findTroisMoinsChers() {
        return vehiculeService.findTroisMoinsChers();
    }

    @Operation(summary = "K9 — véhicules d'une agence")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @Operation(summary = "K10 — véhicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }

    // ===== Jointures J1 à J8 =====

    @Operation(summary = "J1 — véhicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 — véhicules possédant un équipement donné")
    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @Operation(summary = "J3 — véhicules possédant au moins N équipements")
    @GetMapping("/equipements/min/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 — véhicules déjà réservés par un client")
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 — véhicules jamais réservés")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @Operation(summary = "J6 — véhicules en maintenance à une date (aaaa-mm-jj)")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J8 — nombre de véhicules par agence")
    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}
