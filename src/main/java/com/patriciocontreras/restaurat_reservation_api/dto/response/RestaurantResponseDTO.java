package com.patriciocontreras.restaurat_reservation_api.dto.response;

import lombok.Data;

//son fachadas para colocar que se va a poner en una respuesta
//no son clases persistentes
@Data
public class RestaurantResponseDTO {
    private Long id;
    private String nombreRestaurant;
    private String direccion;
    private String numeroTelefono;
    private String comunaNombre;
    private double precioPorPersona;
    private int capacidad;
}
