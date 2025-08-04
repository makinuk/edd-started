package com.makin.services.reservationservice.repository;

import com.makin.services.reservationservice.entity.Reservation;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long>, JpaSpecificationExecutor<Reservation> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Reservation r WHERE r.roomId = :roomId " +
            "AND ((:checkInDate BETWEEN r.checkInDate AND r.checkOutDate) " +
            "OR (:checkOutDate BETWEEN r.checkInDate AND r.checkOutDate) " +
            "OR (r.checkInDate BETWEEN :checkInDate AND :checkOutDate))")
    List<Reservation> findConflictingReservations(@Param("roomId") Long roomId,
                                                  @Param("checkInDate") LocalDate checkInDate,
                                                  @Param("checkOutDate") LocalDate checkOutDate);
}