package com.patriciocontreras.restaurat_reservation_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

//tendra un pull de metodos
// esta clase toma la excepcion la busca en su vitacora y dependiendoi del error
@ControllerAdvice
public class GlobalExeptionHandler {

    //va reviando que tipo de error es
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest request){
        ErrorDetails errorDetails =new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }



    @ExceptionHandler(BadRequestExeption.class)
    public ResponseEntity<ErrorDetails> handleBadRequestException(BadRequestExeption ex,WebRequest request){
       //construye informacion del error y lo devuelve como respuesta
        ErrorDetails errorDetails= new ErrorDetails(LocalDateTime.now(),ex.getMessage(),request.getDescription(false));
       return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex,WebRequest request){
        ErrorDetails errorDetails= new ErrorDetails(LocalDateTime.now(), ex.getMessage(),request.getDescription(false));
        return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
