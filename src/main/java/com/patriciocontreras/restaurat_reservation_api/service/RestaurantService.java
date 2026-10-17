package com.patriciocontreras.restaurat_reservation_api.service;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Restaurant;
import com.patriciocontreras.restaurat_reservation_api.dto.response.RestaurantResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.exception.ResourceNotFoundException;
import com.patriciocontreras.restaurat_reservation_api.mapper.RestaurantMapper;
import com.patriciocontreras.restaurat_reservation_api.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper restaurantMapper;

    //Método para listar todos los restaurantes en formato de pagina

    @Transactional(readOnly = true)
    public Page<RestaurantResponseDTO> getAllRestaurants(Pageable pageable){
        Page<Restaurant>  restaurants =     restaurantRepository.findAll(pageable);
        //toma la lista Restaurant o pagina con map toma cada objeto
        //en este caso cada objeto tipo entity y lo tyransforma a una estructura RestaurantResponseDTO
        return restaurants.map(restaurantMapper::toResponseDto);
    }

    // se tendra la lista de restaurante y se eligira una comuna
    //si se elige una comuna solo se mostraran los restaurantes de esa comuna
    @Transactional(readOnly = true)
    public Page<RestaurantResponseDTO> getRestaurantsByComunaName(String comunaNombre,Pageable pageable){
        Page<Restaurant>  restaurants =     restaurantRepository.findByComunaNombre(comunaNombre,pageable);
        return restaurants.map(restaurantMapper::toResponseDto);
    }

    //método para recuperar detalle de restaurante
    public RestaurantResponseDTO getRestaurantById(Long id){
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Restaurant not found with id: "+ id));
        //en caso que existiera el id del restaurante
        return restaurantMapper.toResponseDto(restaurant);
    }
}
