package com.krakedev.Taller.Excepciones;

import java.io.FileWriter;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuardarContacto {

    static Logger log = LogManager.getLogger(GuardarContacto.class);

    public static void guardar(String nombre,
                               String apellido,
                               String telefono) {

        FileWriter escritor = null;

        try {

            escritor = new FileWriter("contactos.txt", true);

            escritor.write("Nombre: " + nombre + " ");
            escritor.write("Apellido: " + apellido + " ");
            escritor.write("Telefono: " + telefono + " ");
            escritor.write("---------------- ");

            log.info("Contacto guardado");

        } catch (IOException e) {

            log.error("Error al guardar");

        } finally {

            try {

                if (escritor != null) {
                    escritor.close();
                }

            } catch (IOException e) {

                log.error("Error al cerrar archivo");
            }
        }
    }
}