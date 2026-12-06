package com.patriciocontreras.restaurat_reservation_api.dto.response;

import lombok.Data;

//y cuando se procesa la captura de la orden
//se emite esta respuesta
@Data
public class PaypalCaptureResponse {
    private boolean completed;
    //id de la reserva que se comleto
    private Long reservationId;
}
