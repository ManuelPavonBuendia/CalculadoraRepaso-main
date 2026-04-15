package com.example.gs.dam.psp.ejeciciopsp.util.hash;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;

import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.HashException;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogMessages;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogsUtil;

public class HashUtil {

    // Constantes
    private static final String ALGORITMO_SHA = "SHA-256";
    private static final int FACTOR_LONG_HEX = 2;
    private static final int INDICE_INICIO = 0;
    private static final int LONGITUD_BYTE = 1;
    private static final int MASK_BYTE = 0xff;
    private static final char CHAR_PAD_HEX = '0';

    public static String convertirSHA256(String cadena) throws HashException {
        try {
            MessageDigest md = MessageDigest.getInstance(ALGORITMO_SHA);
            byte[] hash = md.digest(cadena.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hash);
        } catch (Exception e) {
            throw new HashException("Error al generar hash", e);
        }
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(FACTOR_LONG_HEX * hash.length);
        for (int i = INDICE_INICIO; i < hash.length; i++) {
            String hex = Integer.toHexString(MASK_BYTE & hash[i]);
            if (hex.length() == LONGITUD_BYTE) {
                hexString.append(CHAR_PAD_HEX);
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public static String comprobarHash(String cadena) {
        try {
            return convertirSHA256(cadena);
        } catch (HashException e) {
            LogsUtil.LOGGER.warning(() -> String.format(LogMessages.ERROR_GENERAR_HASH, e.getMessage()));
            return cadena;
        }
    }
}
