package com.example.demo.dto;

import com.example.demo.enums.CategorieVehicule;
import com.example.demo.enums.StatutVehicule;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

public record VehiculeDTO(
        @Schema(accessMode = Schema.AccessMode.READ_ONLY) Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        Long agenceId) {
}
