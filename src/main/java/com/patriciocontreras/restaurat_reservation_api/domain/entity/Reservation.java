package com.patriciocontreras.restaurat_reservation_api.domain.entity;

import com.patriciocontreras.restaurat_reservation_api.domain.enums.ReservationStatus;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

//tiene la informacion del restaurante

@Entity
@Data
@NoArgsConstructor
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //tiene la informacion del restaurante
    //en un rstaurante se puede realizar muchas reservas
    //pero la reserva pertenece a un restaurante
    @ManyToOne
    @JoinColumn(name = "restaurant_id",nullable = false)
    private Restaurant restaurant;

    //tiene referencia del cliente
   //un cliente puede generar muchas reservas
    //pero una reserva pertenece a un cliente
    @ManyToOne
    @JoinColumn(name = "client_id",nullable = false)
    private User client;

    //fecha que realizare la reserva
    @Column(name = "reservation_date",nullable = false)
    private LocalDateTime reservationDate;

    //para cuantas personas quiero esa reserva
    @Column(name = "number_of_people",nullable = false)
    private int numberOfPeople;

    // estado de la reserva- si esta pendiente o pagada
    @Enumerated(EnumType.STRING)
    @Column(name = "status",nullable = false)
    private ReservationStatus status;

    //informacion adicional tiene valor nulo u opcional
    @Column(name = "additional_info")
    private String additionalInfo;

    //valor calculado para guardar en base de datos
    @Column(name = "total_amount",nullable = false)
    private Double totalAmount;

    //calcular monto a pagar
    //número de persona que se esta generando la
    public void calculateTotalAmount() {
        this.totalAmount = this.numberOfPeople * restaurant.getPrecioPorPersona();
    }


}
