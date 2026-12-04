package com.example.demo.service;

import com.example.demo.dto.VehiculeDTO;
import com.example.demo.entity.Equipement;
import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    Vehicule create(Vehicule vehicule);

    Vehicule findById(Long id);

    List<Vehicule> findAll();

    Vehicule update(Long id, Vehicule vehicule);

    void deleteById(Long id);

    Vehicule affecterEquipement(Long vehiculeId, Long equipementId);

    Vehicule desaffecterEquipement(Long vehiculeId, Long equipementId);

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long agenceId);

    List<Equipement> findEquipements(Long vehiculeId);

    Vehicule retirerAgence(Long vehiculeId);

    VehiculeDTO getVehiculeDTO(Long id);

    List<Vehicule> getVehiculesCategorie(CategorieVehicule categorie);

    List<Vehicule> getVehiculesCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    List<Vehicule> findVehiculesReservesParEmailClient(String email);
}
