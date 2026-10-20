package com.patriciocontreras.restaurat_reservation_api.controller;

import com.patriciocontreras.restaurat_reservation_api.dto.response.ComunaResponseDTO;
import com.patriciocontreras.restaurat_reservation_api.service.ComunaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/comunas")
public class ComunaController {

    private final ComunaService comunaService;

    //Listar todas las comunas
    @GetMapping
    public ResponseEntity<List<ComunaResponseDTO>> getAllComunas(){
        List<ComunaResponseDTO> comunas =   comunaService.getAllComunas();
        return  ResponseEntity.ok(comunas);
    }
}
