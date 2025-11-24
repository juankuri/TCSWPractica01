/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica01;

import java.util.logging.Logger;

/**
 *
 * @author kuri
 */
public class Saludo extends Mensaje {

    private final Logger logger = Logger.getLogger(Saludo.class.getName());

    @Override
    public void msg() {
        logger.info("hola mundo...");
    }

}
