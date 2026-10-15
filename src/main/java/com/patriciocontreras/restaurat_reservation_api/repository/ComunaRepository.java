package com.patriciocontreras.restaurat_reservation_api.repository;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Comuna;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComunaRepository extends JpaRepository<Comuna,Long> {
    //búsqueda de comunas por nombre
    Optional<Comuna> findByComunaNombre(String comunaNombre);
}
