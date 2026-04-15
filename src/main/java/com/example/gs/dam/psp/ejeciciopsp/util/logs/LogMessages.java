package com.example.gs.dam.psp.ejeciciopsp.util.logs;

public final class LogMessages {

    private LogMessages() {
    }

    public static final String SERVIDOR_INICIADO = "Servidor iniciado en puerto: %d";
    public static final String ERROR_GENERAR_HASH = "Error al generar hash: %s";
    public static final String ERROR_GENERAL = "Ha ocurrido un error: %s";
    public static final String ERROR_CONEXION_MSG = "Error de conexión: %s";
    public static final String ERROR_CONEXION_THROW = "Error en la conexión";
    public static final String ERROR_CIFRADO_MSG = "Error de cifrado: %s";
    public static final String ERROR_CIFRADO_THROW = "Error en cifrado/descifrado";
    public static final String ERROR_NEGATIVOS = "No se permiten negativos";
    public static final String MENSAJE_ERROR_FORMATO = "ERROR FORMATO";
    public static final String MENSAJE_ERROR_HASH = "ERROR HASH";
    public static final String MENSAJE_ERROR_OPERACION = "ERROR OPERACION";
    public static final String MENSAJE_ERROR_IO = "Conexión cerrada o problema de I/O: %s";
    
    // Mensajes de ClienteArranque
    public static final String ERROR_CLIENTE_MSG = "Error en cliente: %s";
    public static final String ERROR_INESPERADO_MSG = "Error inesperado: %s";
}
