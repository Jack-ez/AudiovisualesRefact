package persistence;

import java.io.*;
import java.util.*;

import uni1a.*;

public class ArchivoTemporada {

    public static void cargarTemporadas(
            String archivo,
            List<SerieDeTV> series) {

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                String titulo =
                        datos[0];

                Temporada temporada =
                        new Temporada(
                                Integer.parseInt(
                                        datos[1]),
                                Integer.parseInt(
                                        datos[2]));

                for (SerieDeTV serie :
                        series) {

                    if (serie.getTitulo()
                            .equalsIgnoreCase(
                                    titulo)) {

                        serie.agregarTemporada(
                                temporada);
                    }
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Error leyendo temporadas: "
                            + e.getMessage());
        }
    }
}