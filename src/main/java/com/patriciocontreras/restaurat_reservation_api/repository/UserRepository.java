package com.patriciocontreras.restaurat_reservation_api.repository;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    //Buscar usuario por correo
    //evita crear un usuario que tenga ya un email registrado en el sistema
    Optional<User> findOneByEmail(String email);
    //Verificar si el usuario existe mediante un correo

    boolean existsByEmail(String email);
}
