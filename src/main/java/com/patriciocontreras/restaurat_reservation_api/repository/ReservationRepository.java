package com.patriciocontreras.restaurat_reservation_api.repository;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    // se necesita recuperar las reservas por cliente
   // se ocupa una query personalizada
    @Query("SELECT r FROM Reservation r WHERE r.client.id=:clientId")
    List<Reservation> findByClientId(@Param("clientId") Long clientId);
}
