package com.patriciocontreras.restaurat_reservation_api.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    //cuando se quiere registrar un objeto que no pertenece al ecosistema de spring
    //@Bean indica que este metdodo devuelve una instancia de mapper
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

}
