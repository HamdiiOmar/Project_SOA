package com.example.demo.service;

import com.example.demo.dto.NbVehiculesAgenceDTO;
import com.example.demo.dto.VehiculeRequestDTO;
import com.example.demo.dto.VehiculeResponseDTO;
import com.example.demo.dto.VehiculeResumeDTO;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    VehiculeResponseDTO findById(Long id);

    List<VehiculeResumeDTO> findAll();

    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);

    void deleteById(Long id);

    VehiculeResponseDTO affecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDTO desaffecterEquipement(Long vehiculeId, Long equipementId);

    VehiculeResponseDTO addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId);

    List<Equipement> findEquipements(Long vehiculeId);

    VehiculeResponseDTO retirerAgence(Long vehiculeId);

    List<VehiculeResumeDTO> getVehiculesCategorie(CategorieVehicule categorie);

    List<VehiculeResumeDTO> getVehiculesCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findVehiculesReservesParEmailClient(String email);

    // Keywords K1 à K10
    List<VehiculeResumeDTO> findByMarque(String marque);

    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);

    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);

    List<VehiculeResumeDTO> findByModeleContenant(String motCle);

    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);

    boolean existeImmatriculation(String immatriculation);

    long compterParStatut(StatutVehicule statut);

    List<VehiculeResumeDTO> findTroisMoinsChers();

    List<VehiculeResumeDTO> findByAgence(Long agenceId);

    List<VehiculeResumeDTO> findSansAgence();

    // Jointures J1 à J8
    List<VehiculeResumeDTO> findByVilleAgence(String ville);

    List<VehiculeResumeDTO> findByEquipement(String libelle);

    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);

    List<VehiculeResumeDTO> findReservesParClient(Long clientId);

    List<VehiculeResumeDTO> findJamaisReserves();

    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);

    List<NbVehiculesAgenceDTO> compterParAgence();
}
