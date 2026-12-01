package com.patriciocontreras.restaurat_reservation_api.domain.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "restaurantes")
public class Restaurant {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_restaurant",nullable = false)
    private String nombreRestaurant;

    @Column(name = "direccion",nullable = false)
    private String direccion;

    @Column(name = "numero_telefono",nullable = false)
    private String numeroTelefono;

    @Column(name = "precio_por_persona",nullable = false)
    private double precioPorPersona;

    @Column(name = "capacidad",nullable = false)
    private int capacidad;
// se va a filtrar los restaurantes por comuna
// se va a tener muchos registros u objetos de la clase restaurant
//que se van a  asociar con una instancia  o con un solo objeto
 //de la comuna
    @ManyToOne
    @JoinColumn(name = "comuna_id",nullable = false,foreignKey=@ForeignKey(name = "FK_RESTAURANT_COMUNA"))
    private Comuna comuna;
}
