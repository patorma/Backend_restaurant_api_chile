package com.patriciocontreras.restaurat_reservation_api.mapper;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Comuna;
import com.patriciocontreras.restaurat_reservation_api.dto.response.ComunaResponseDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

/*En Spring, @Component es una anotación de nivel de clase
que le indica al framework que debe crear y gestionar automáticamente
 un objeto (conocido como bean) de esa clase*/
@RequiredArgsConstructor
@Component
public class ComunaMapper {

    //inyectamos la una depencia del model mapper
    // en spring para hacer inyeccion de depencia se necesita un constructor
    private final ModelMapper modelMapper;

    // este metodo  recibe una entidad  y la toma esta para transformarla
    // a la estructura del DTO
    //el metodo map del objeto modelMapper se encarga de eso7
    //toma la estructura de la entidad como dato de entrada y mapearlo
    //para tener un objeto de tipo ComunaResponseDTO
    //trabaja uno a uno de objeto a un objeto resultante
    public ComunaResponseDTO toResponseDto(Comuna comuna){
        return modelMapper.map(comuna,ComunaResponseDTO.class);
    }

    //a veces me van a pasar una lista de entidades de entrada
    //recorro la lista transformando,la en un flujo de datos mediante un stream
    //por cada flujo u objeto que recorro se hace la transformacion con el map
    //y haciendo la transformacion llamando al metodo oResponseDto
    //this::toResponseDto es igual a usar comuna -> toResponseDto(comuna).
    public List<ComunaResponseDTO> toResponseDtoList(List<Comuna> comunas){
        return comunas.stream()
                .map(this::toResponseDto)
                .toList();
    }
}
