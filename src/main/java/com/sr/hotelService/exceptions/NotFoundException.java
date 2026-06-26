package com.sr.hotelService.exceptions;

import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.NotActiveException;

@RestControllerAdvice
public class NotFoundException extends RuntimeException{
    public  NotFoundException(String message){
         super(message);
     }
     public NotFoundException(){
        super(" Resource not found Exception ");
     }
}
