package com.patriciocontreras.restaurat_reservation_api.dto.request;

import lombok.Data;
//Inicio de sesion o autenticación
@Data
public class AuthRequestDTO {

    private String email;
    private String password;
}
