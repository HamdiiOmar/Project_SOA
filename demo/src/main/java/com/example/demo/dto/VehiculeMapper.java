package com.example.demo.dto;

import com.example.demo.entity.Agence;
import com.example.demo.entity.Vehicule;

public final class VehiculeMapper {

    private VehiculeMapper() {
    }

    public static VehiculeDTO toDto(Vehicule vehicule) {
        Agence agence = vehicule.getAgence();
        return new VehiculeDTO(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                agence == null ? null : agence.getIdAgence());
    }

    public static Vehicule toEntity(VehiculeDTO dto) {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(dto.idVehicule());
        vehicule.setImmatriculation(dto.immatriculation());
        vehicule.setMarque(dto.marque());
        vehicule.setModele(dto.modele());
        vehicule.setCategorie(dto.categorie());
        vehicule.setTarifJournalier(dto.tarifJournalier());
        vehicule.setStatut(dto.statut());
        if (dto.agenceId() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.agenceId());
            vehicule.setAgence(agence);
        }
        return vehicule;
    }
}
