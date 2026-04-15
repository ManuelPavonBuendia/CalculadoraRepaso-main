package com.example.gs.dam.psp.ejeciciopsp.controlador;

import java.io.IOException;
import java.net.Socket;

import com.example.gs.dam.psp.ejeciciopsp.modelo.Calculadora;
import com.example.gs.dam.psp.ejeciciopsp.util.cifrado.AESUtil;
import com.example.gs.dam.psp.ejeciciopsp.util.conexion.Common;
import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.CifradoException;
import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.ClienteConexionException;
import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.NumeroInvalidoException;
import com.example.gs.dam.psp.ejeciciopsp.util.hash.HashUtil;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogMessages;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogsUtil;
import com.example.gs.dam.psp.ejeciciopsp.vista.VistaCliente;

public class ClienteControlador {

    private final Calculadora modelo;
    private final VistaCliente vista;
    private final Socket socket;

    private static final String FORMATO_MENSAJE = "%s,%s";
    private static final String PASS_AES = "1234567890123456";

    public ClienteControlador(Socket socket, Calculadora modelo, VistaCliente vista) {
        this.socket = socket;
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() throws ClienteConexionException, CifradoException {
        try {
            Common common = new Common(socket);

            String entrada = vista.pedirNumero();
            String entradaHash = HashUtil.comprobarHash(entrada);

            String mensaje = String.format(FORMATO_MENSAJE, entrada, entradaHash);
            String mensajeCifrado = AESUtil.cifrar(mensaje, PASS_AES);

            common.escribir(mensajeCifrado);
            String resultadoCifrado = common.leer();
            String resultado = AESUtil.descifrar(resultadoCifrado, PASS_AES);

            vista.mostrarResultado(resultado);

        } catch (IOException e) {
            LogsUtil.LOGGER.severe(String.format(LogMessages.ERROR_CONEXION_MSG, e.getMessage()));
            throw new ClienteConexionException(LogMessages.ERROR_CONEXION_THROW, e);
        } catch (CifradoException | NumeroInvalidoException e) {
            LogsUtil.LOGGER.severe(String.format(LogMessages.ERROR_CIFRADO_MSG, e.getMessage()));
            throw new CifradoException(LogMessages.ERROR_CIFRADO_THROW, e);
        }
    }
}
