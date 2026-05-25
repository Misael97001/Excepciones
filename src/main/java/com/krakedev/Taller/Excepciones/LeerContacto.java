package com.krakedev.Taller.Excepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeerContacto {

    static Logger log = LogManager.getLogger(LeerContacto.class);

    public static void leer() {

        BufferedReader lector = null;

        try {

            FileReader archivo = new FileReader("fantasma.txt");

            lector = new BufferedReader(archivo);

            String linea;

            for (int i = 0; i < 100; i++) {

                linea = lector.readLine();

                if (linea == null) {
                    break;
                }

                System.out.println(linea);
            }

            log.info("Archivo leído");

        } catch (FileNotFoundException e) {

            log.error("Archivo no encontrado");

        } catch (IOException e) {

            log.error("Error al leer archivo");

        } finally {

            try {

                if (lector != null) {
                    lector.close();
                }

            } catch (IOException e) {

                log.error("Error al cerrar lector");
            }
        }
    }
}