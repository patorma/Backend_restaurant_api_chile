package com.patriciocontreras.restaurat_reservation_api.service;

import com.patriciocontreras.restaurat_reservation_api.domain.entity.Comuna;
import com.patriciocontreras.restaurat_reservation_api.dto.response.ComunaResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.mapper.ComunaMapper;
import com.patriciocontreras.restaurat_reservation_api.repository.ComunaRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// se tiene un constructorpara hacer una inyeccion de depencias a repository
@RequiredArgsConstructor
@Service
public class ComunaService {

    // se hace la inyeccion de depencias
    private final ComunaRepository comunaRepository;
    private final ComunaMapper comunaMapper;

    //método para listar todos las coumnas

    @Transactional(readOnly = true)
    public List<ComunaResponseDTO> getAllComunas(){

        List<Comuna> comunas =   comunaRepository.findAll();//retorna todos los registros de la bd en una coleccion tipo list
        //el mapper toma la lista de tipo comuna y devuel el response dto
        return comunaMapper.toResponseDtoList(comunas);
    }
}
