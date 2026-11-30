package com.patriciocontreras.restaurat_reservation_api.dto.paypal;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

//respuesta del pedido
@Data
public class OrderResponse {
    private String id;
    private String status;
//Medio de pago
    @JsonProperty("payment_source")
    private PaymentSource paymentSource;

    private List<Link> links;
}
