package com.example.gs.dam.psp.ejeciciopsp.util.logs;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogsUtil {

    private static boolean inicializado = false;

    private static final String RUTA_LOG = "src/ficherosLog/app.log";
    private static final String NOMBRE_LOGGER = "Cliente";
    public static final Logger LOGGER = Logger.getLogger(NOMBRE_LOGGER);

    public static Logger getLogger() {
        if (!inicializado) {
            try {
                FileHandler fh = new FileHandler(RUTA_LOG, true);
                fh.setFormatter(new SimpleFormatter());

                LOGGER.addHandler(fh);
                LOGGER.setUseParentHandlers(false);

                inicializado = true;

            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return LOGGER;
    }
}
