package com.patriciocontreras.restaurat_reservation_api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

//es la respuesta cuando la solicitud de crear una orden de pago
//se va a generar y en ese momento loq ue se va a recinir es
//como respuesta es simplemente una url que me entrega paypal

@AllArgsConstructor
@Data
public class PaypalOrderResponse {
    private String paypalUrl;
}
