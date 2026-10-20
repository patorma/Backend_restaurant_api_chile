package com.patriciocontreras.restaurat_reservation_api.controller;

import com.patriciocontreras.restaurat_reservation_api.dto.response.RestaurantResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;
//se pone page porque la informacion ira paginada
    @GetMapping("/page")
    public ResponseEntity<Page<RestaurantResponseDTO>>  getAllRestaurants(
            @PageableDefault(size = 5) Pageable pageable){
        Page<RestaurantResponseDTO> restaurants = restaurantService.getAllRestaurants(pageable);
       return ResponseEntity.ok(restaurants);
    }

    //filtra los retaurantes por comuna
    // se usa @RequestParam porque los datos se enviaran por formulario
    @GetMapping("/page/comuna")
    public ResponseEntity<Page<RestaurantResponseDTO>> findByComunaName(
             @RequestParam String comunaNombre,
             @PageableDefault(sort = "comuna.comunaNombre", size = 5) Pageable pageable){
       Page<RestaurantResponseDTO> restaurants = restaurantService.getRestaurantsByComunaName(comunaNombre,pageable);
       return ResponseEntity.ok(restaurants);
    }


    @GetMapping("/{id}")
    public ResponseEntity<RestaurantResponseDTO> getRestaurantById(@PathVariable Long id){
        RestaurantResponseDTO restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }
}
