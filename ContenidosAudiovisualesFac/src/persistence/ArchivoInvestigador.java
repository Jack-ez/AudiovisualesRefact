package persistence;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import uni1a.Documental;
import uni1a.Investigador;

public class ArchivoInvestigador {

    public static void cargarInvestigadores(
            String archivo,
            List<Documental> documentales) {

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                String tituloDocumental =
                        datos[0];

                Investigador investigador =
                        new Investigador(
                                datos[1],
                                datos[2]);

                for (Documental documental :
                        documentales) {

                    if (documental.getTitulo()
                            .equalsIgnoreCase(
                                    tituloDocumental)) {

                        documental.setInvestigador(
                                investigador);
                    }
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Error leyendo investigadores: "
                            + e.getMessage());
        }
    }
}