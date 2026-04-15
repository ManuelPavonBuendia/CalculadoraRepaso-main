package com.example.gs.dam.psp.ejeciciopsp;

import java.net.Socket;
import java.util.logging.Logger;

import com.example.gs.dam.psp.ejeciciopsp.controlador.ClienteControlador;
import com.example.gs.dam.psp.ejeciciopsp.modelo.Calculadora;
import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.ClienteConexionException;
import com.example.gs.dam.psp.ejeciciopsp.util.excepciones.CifradoException;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogMessages;
import com.example.gs.dam.psp.ejeciciopsp.util.logs.LogsUtil;
import com.example.gs.dam.psp.ejeciciopsp.vista.VistaCliente;

public class ClienteArranque {

    public static final int PUERTO = 8888;
    public static final String HOST = "localhost";

    public static void main(String[] args) {

        VistaCliente vista = new VistaCliente();
        Calculadora modelo = new Calculadora();

        try (Socket clienteSocket = new Socket(HOST, PUERTO)) {
            ClienteControlador controlador = new ClienteControlador(clienteSocket, modelo, vista);
            controlador.iniciar();
        } catch (ClienteConexionException e) {
            LogsUtil.LOGGER.severe(String.format(LogMessages.ERROR_CLIENTE_MSG, e.getMessage()));
        } catch (CifradoException e) {
            LogsUtil.LOGGER.severe(String.format(LogMessages.ERROR_CIFRADO_MSG, e.getMessage()));
        } catch (Exception e) {
            LogsUtil.LOGGER.severe(String.format(LogMessages.ERROR_INESPERADO_MSG, e.getMessage()));
        }
    }
}
