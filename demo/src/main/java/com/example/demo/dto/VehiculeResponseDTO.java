package com.example.demo.dto;

import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> libellesEquipements) {
}
