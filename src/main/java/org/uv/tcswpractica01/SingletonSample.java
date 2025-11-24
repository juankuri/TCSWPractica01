package org.uv.tcswpractica01;

import java.util.logging.Logger;

public class SingletonSample {

    private static final Logger logger = Logger.getLogger(SingletonSample.class.getName());

    private static SingletonSample instancia = null;

    private SingletonSample() {
    }

    public static void principal() {
        logger.info("metodo");
    }

    static {
        logger.info("Bloque");
    }

    public static SingletonSample getInstance() {
        return instancia;
    }

}
