package com.patriciocontreras.restaurat_reservation_api.repository;


import com.patriciocontreras.restaurat_reservation_api.domain.entity.Restaurant;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RestaurantRepository  extends JpaRepository<Restaurant,Long> {
   //JPQL = Java Persistence Query Languaje
    @Query("SELECT r FROM Restaurant r  WHERE  r.comuna.comunaNombre = :comunaNombre")
    Page<Restaurant> findByComunaNombre(@Param("comunaNombre") String comunaNombre, Pageable pageable);
}
