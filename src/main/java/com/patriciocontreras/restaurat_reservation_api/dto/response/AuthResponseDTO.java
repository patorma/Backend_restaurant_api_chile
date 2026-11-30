package com.patriciocontreras.restaurat_reservation_api.dto.response;

import lombok.Data;

/*Respuesta que se va a obtener una vez que el usuario tenga un
 * inicio de sesion exitoso*/
@Data
public class AuthResponseDTO {
    private String token;//muestra el token y la firm a del usuario

    //muestra la informacion del usuario que esta iniciando sesion
    private UserProfileResponseDTO user;
}
