package com.patriciocontreras.restaurat_reservation_api.controller;

import com.patriciocontreras.restaurat_reservation_api.dto.request.ReservationRequestDTO;
import com.patriciocontreras.restaurat_reservation_api.dto.response.ReservationResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationResponseDTO> createReservation(
            @RequestBody  @Validated ReservationRequestDTO reservationRequestDTO){

        ReservationResponseDTO reservationResponseDTO = reservationService
                                .createReservation(reservationRequestDTO);

       return new ResponseEntity<>(reservationResponseDTO, HttpStatus.CREATED);
    }
   //todas las reservas por cliente
    @GetMapping("/my-reservations")
    public ResponseEntity<List<ReservationResponseDTO>> getMyReservations(){

        List<ReservationResponseDTO> reservations  = reservationService
                .getReservationsByClientId();
        return new ResponseEntity<>(reservations, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDTO> getReservationById(
            @PathVariable Long id){

        ReservationResponseDTO reservation  = reservationService
                .getReservationById(id);
        return new ResponseEntity<>(reservation, HttpStatus.OK);
    }
}
