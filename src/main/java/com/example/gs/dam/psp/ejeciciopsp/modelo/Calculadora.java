package com.example.gs.dam.psp.ejeciciopsp.modelo;

import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.OperacionNoValidaException;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogMessages;

public class Calculadora {

    // Constantes
    private static final double NUMERO_NEGATIVO = 0;
    private static final double EXPONENTE = 2;

    public Double calcular(double n1) throws OperacionNoValidaException {
        if (n1 < NUMERO_NEGATIVO) {
            throw new OperacionNoValidaException(LogMessages.ERROR_NEGATIVOS);
        }
        return Math.pow(n1, EXPONENTE);
    }
}
