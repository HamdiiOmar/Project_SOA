package com.example.demo.repository;

import com.example.demo.entity.Reservation;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("""
            SELECT res
            FROM Reservation res
            WHERE res.dateDebut < :d
            """)
    List<Reservation> afficherReservationparDate(@Param("d") LocalDate date);
}
