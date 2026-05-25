package com.krakedev.Taller.Excepciones;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Test {

    static Logger log = LogManager.getLogger(Test.class);

    public static void main(String[] args) {

        String telefono = "123";

        try {

            ValidarContacto.validarTelefono(telefono);

            GuardarContacto.guardar(
                    "Maria",
                    "Gomez",
                    telefono);

            LeerContacto.leer();

            log.info("Todo correcto");

        } catch (IllegalArgumentException e) {

            log.error("Telefono invalido");
        }
    }
}