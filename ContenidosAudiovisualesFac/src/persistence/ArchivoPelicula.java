package persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import uni1a.Pelicula;

public class ArchivoPelicula {

    public static List<Pelicula> leerPeliculas(
            String archivo) {

        List<Pelicula> peliculas =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                Pelicula pelicula =
                        new Pelicula(
                                datos[0],
                                Integer.parseInt(datos[1]),
                                datos[2],
                                datos[3]);

                peliculas.add(pelicula);
            }

        } catch (IOException e) {

            System.out.println(
                    "Error leyendo películas: "
                            + e.getMessage());
        }

        return peliculas;
    }

    public static void guardarPeliculas(
            String archivo,
            List<Pelicula> peliculas) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(archivo))) {

            for (Pelicula pelicula :
                    peliculas) {

                bw.write(
                        pelicula.getTitulo()
                                + ","
                                + pelicula.getDuracionEnMinutos()
                                + ","
                                + pelicula.getGenero()
                                + ","
                                + pelicula.getEstudio());

                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error guardando películas: "
                            + e.getMessage());
        }
    }
}