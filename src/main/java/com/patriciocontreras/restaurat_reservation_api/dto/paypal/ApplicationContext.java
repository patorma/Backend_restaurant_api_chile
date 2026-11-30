package com.patriciocontreras.restaurat_reservation_api.dto.paypal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApplicationContext {
// nombre de empresa que realizara el pago
    @JsonProperty("brand_name")
    private String brandName;
// direccion url donde se mostrara en el front la confirmacion del pago por paypal
    @JsonProperty("return_url")
    private String  returnUrl;

    @JsonProperty("cancel_url")
    private String cancelUrl;


}
