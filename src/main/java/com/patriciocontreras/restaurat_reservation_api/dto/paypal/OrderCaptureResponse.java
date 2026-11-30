package com.patriciocontreras.restaurat_reservation_api.dto.paypal;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

//se captura el pago
@Data
public class OrderCaptureResponse {
    private String status;// se retorna estado de solicitud
//informacion de los pagos PurchaseUnit
    @JsonProperty("purchase_units")
    private List<PurchaseUnit> purchaseUnits;
}
