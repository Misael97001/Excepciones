package com.krakedev.Taller.Excepciones;

public class ValidarContacto {

    public static void validarTelefono(String telefono)
            throws IllegalArgumentException {

        if (telefono.length() != 10) {

            throw new IllegalArgumentException(
                    "Telefono incorrecto");
        }
    }
}