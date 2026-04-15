package com.example.gs.dam.psp.ejeciciopsp.util.excepciones;

public class AppException extends Exception {

    public AppException(String mensaje) {
        super(mensaje);
    }

    public AppException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}