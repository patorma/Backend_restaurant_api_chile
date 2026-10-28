package com.patriciocontreras.restaurat_reservation_api.dto.response;

import lombok.Data;

/*Respuesta que se va a obtener una vez que el usuario tenga un
 * inicio de sesion exitoso*/
@Data
public class AuthResponseDTO {
    private String token;

    //muestra la informacion del user que se implemento antes
    private UserProfileResponseDTO user;
}
