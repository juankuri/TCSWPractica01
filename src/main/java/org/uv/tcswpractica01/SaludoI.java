package org.uv.tcswpractica01;

import java.util.logging.Level;
import java.util.logging.Logger;

public class SaludoI implements IMensaje {

    @Override
    public void imprimir() {
        Logger.getLogger(Saludo.class.getName()).log(Level.INFO, "Hola mundo..");
    }

}
