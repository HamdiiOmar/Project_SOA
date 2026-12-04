package com.example.demo.repository;

import com.example.demo.entity.Vehicule;
import com.example.demo.enums.CategorieVehicule;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    @Query("""
            SELECT DISTINCT v
            FROM Vehicule v
            JOIN v.reservations r
            JOIN r.client c
            WHERE c.email = :email
            """)
    List<Vehicule> findVehiculesReservesParEmailClient(@Param("email") String email);
}
