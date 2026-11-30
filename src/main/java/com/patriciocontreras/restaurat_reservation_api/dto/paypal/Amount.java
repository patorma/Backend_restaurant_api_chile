package com.patriciocontreras.restaurat_reservation_api.dto.paypal;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Amount {
// el monto
    @JsonProperty("currency_code")
    private String currencyCode;
    private String value;
}
