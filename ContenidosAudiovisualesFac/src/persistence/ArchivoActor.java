package persistence;

import java.io.*;
import java.util.*;

import uni1a.Actor;
import uni1a.Pelicula;

public class ArchivoActor {

    public static void cargarActores(
            String archivo,
            List<Pelicula> peliculas) {

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                String titulo =
                        datos[0];

                Actor actor =
                        new Actor(
                                datos[1],
                                Integer.parseInt(datos[2]));

                for (Pelicula pelicula :
                        peliculas) {

                    if (pelicula.getTitulo()
                            .equalsIgnoreCase(
                                    titulo)) {

                        pelicula.agregarActor(
                                actor);
                    }
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Error leyendo actores: "
                            + e.getMessage());
        }
    }
}
