package com.patriciocontreras.restaurat_reservation_api.mapper;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Restaurant;
import com.patriciocontreras.restaurat_reservation_api.dto.response.RestaurantResponseDTO;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import java.util.List;
import java.awt.*;

@RequiredArgsConstructor
@Component
public class RestaurantMapper {

    private final ModelMapper modelMapper;

    public RestaurantResponseDTO toResponseDto(Restaurant restaurant){
        return modelMapper.map(restaurant,RestaurantResponseDTO.class);
    }

    /*Primero se llama a toResponseDto porque convierte cada objeto Comuna en su DTO.
Después se usa toList() para juntar todos esos DTO en una lista final.*/
    public List<RestaurantResponseDTO> toResponseDtoList(List<Restaurant> restaurants){
        return restaurants.stream()
                .map(this::toResponseDto)
                .toList();
    }
}
