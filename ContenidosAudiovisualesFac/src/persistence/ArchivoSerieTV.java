package persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import uni1a.SerieDeTV;

public class ArchivoSerieTV {

    public static List<SerieDeTV> leerSeries(
            String archivo) {

        List<SerieDeTV> series =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                SerieDeTV serie =
                        new SerieDeTV(
                                datos[0],
                                Integer.parseInt(datos[1]),
                                datos[2],
                                Integer.parseInt(datos[3]));

                series.add(serie);
            }

        } catch (IOException e) {

            System.out.println(
                    "Error leyendo series: "
                            + e.getMessage());
        }

        return series;
    }
    public static void guardarSeries(
            String archivo,
            List<SerieDeTV> series) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(archivo))) {

            for (SerieDeTV serie : series) {

                bw.write(
                        serie.getTitulo() + "," +
                        serie.getDuracionEnMinutos() + "," +
                        serie.getGenero() + "," +
                        serie.getNumeroTemporadas());

                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error guardando series: "
                            + e.getMessage());
        }
    }
}
