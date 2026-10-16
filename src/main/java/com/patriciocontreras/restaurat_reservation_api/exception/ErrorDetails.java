package com.patriciocontreras.restaurat_reservation_api.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

//clase tipo dto para mandar solo la informacion necesaria al frontend
@Data
@AllArgsConstructor
public class ErrorDetails {

    //la fecha que se da el error
    private LocalDateTime timestamp;
    //mensaje del error
    private String message;

    //detalle del error
    private String details;
}
