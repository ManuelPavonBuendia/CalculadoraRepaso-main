package com.example.gs.dam.psp.ejeciciopsp.util.logs;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LogsUtil {

    private static boolean inicializado = false;
    private static Logger logger;

    public static final Logger LOGGER = getLogger();

    private static final String RUTA_LOG = "src/ficherosLog/app.log";
    private static final String NOMBRE_LOGGER = "Cliente";

    public static Logger getLogger() {
        if (logger == null) {
            logger = Logger.getLogger(NOMBRE_LOGGER);

            if (!inicializado) {
                try {
                    FileHandler fh = new FileHandler(RUTA_LOG, true);
                    fh.setFormatter(new SimpleFormatter());

                    logger.addHandler(fh);
                    logger.setUseParentHandlers(false);

                    inicializado = true;

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        return logger;
    }
}
