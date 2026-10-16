package com.patriciocontreras.restaurat_reservation_api.exception;
//cuando se requiera buscar un recuirso y no se encuentra
public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(){
        super();
    }

    public ResourceNotFoundException(String message){
        super(message);
    }

}
