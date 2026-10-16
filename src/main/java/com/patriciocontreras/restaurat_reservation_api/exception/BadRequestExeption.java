package com.patriciocontreras.restaurat_reservation_api.exception;

//ocurre cuando la peticion esta mandada mal formada , una mala estructura
public class BadRequestExeption extends RuntimeException {

    public BadRequestExeption(){
        super();
    }
    public BadRequestExeption(String message){
        super(message);
    }
}
