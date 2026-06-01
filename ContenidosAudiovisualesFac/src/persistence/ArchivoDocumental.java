package persistence;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import uni1a.Documental;
import uni1a.Investigador;

public class ArchivoDocumental {

    public static List<Documental>
    leerDocumentales(String archivo) {

        List<Documental> documentales =
                new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(
                             new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos =
                        linea.split(",");

                Investigador investigador =
                        new Investigador(
                                datos[4],
                                datos[5]);

                Documental documental =
                        new Documental(
                                datos[0],
                                Integer.parseInt(datos[1]),
                                datos[2],
                                datos[3],
                                investigador);

                documentales.add(documental);
            }

        } catch (IOException e) {

            System.out.println(
                    "Error leyendo documentales: "
                            + e.getMessage());
        }

        return documentales;
    }
    
    public static void guardarDocumentales(
            String archivo,
            List<Documental> documentales) {

        try (BufferedWriter bw =
                     new BufferedWriter(
                             new FileWriter(archivo))) {

            for (Documental documental : documentales) {

                bw.write(
                        documental.getTitulo() + "," +
                        documental.getDuracionEnMinutos() + "," +
                        documental.getGenero() + "," +
                        documental.getTema() + "," +
                        documental.getInvestigador().getNombre() + "," +
                        documental.getInvestigador().getEspecialidad());

                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println(
                    "Error guardando documentales: "
                            + e.getMessage());
        }
    }
}
