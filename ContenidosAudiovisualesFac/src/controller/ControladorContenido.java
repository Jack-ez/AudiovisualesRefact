package controller;

import java.util.ArrayList;
import java.util.List;

import persistence.ArchivoDocumental;
import persistence.ArchivoPelicula;
import persistence.ArchivoSerieTV;

import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Pelicula;
import uni1a.SerieDeTV;

import persistence.ArchivoActor;
import persistence.ArchivoTemporada;
import persistence.ArchivoInvestigador;

import view.VistaContenido;

public class ControladorContenido {

    private VistaContenido vista;

    private List<ContenidoAudiovisual> contenidos =
            new ArrayList<>();

    public ControladorContenido(
            VistaContenido vista) {

        this.vista = vista;

        cargarDatos();
    }

    private void cargarDatos() {

        List<Pelicula> peliculas =
                ArchivoPelicula.leerPeliculas(
                        "peliculas.csv");

        ArchivoActor.cargarActores(
                "actores.csv",
                peliculas);

        contenidos.addAll(peliculas);

        List<SerieDeTV> series =
                ArchivoSerieTV.leerSeries(
                        "series.csv");

        ArchivoTemporada.cargarTemporadas(
                "temporadas.csv",
                series);

        contenidos.addAll(series);

        List<Documental> documentales =
                ArchivoDocumental
                        .leerDocumentales(
                                "documentales.csv");

        ArchivoInvestigador
                .cargarInvestigadores(
                        "investigadores.csv",
                        documentales);

        contenidos.addAll(documentales);
    }

    public void iniciar() {

        int opcion;

        do {

            vista.mostrarMenu();

            opcion = vista.leerOpcion();

            switch(opcion) {

                case 1:
                    mostrarContenidos();
                    break;

                case 2:

                    guardarDatos();

                    vista.mostrarMensaje(
                            "Datos guardados correctamente.");

                    vista.mostrarMensaje(
                            "Saliendo del sistema...");
                    break;

                default:

                    vista.mostrarMensaje(
                            "Opción inválida");
            }

        } while(opcion != 2);
    }

    private void mostrarContenidos() {

        for(ContenidoAudiovisual contenido
                : contenidos) {

            contenido.mostrarDetalles();

            System.out.println(
                    "--------------------------------");
        }
    }

    private void guardarDatos() {

        List<Pelicula> peliculas =
                new ArrayList<>();

        List<SerieDeTV> series =
                new ArrayList<>();

        List<Documental> documentales =
                new ArrayList<>();

        for (ContenidoAudiovisual contenido
                : contenidos) {

            if (contenido instanceof Pelicula) {

                peliculas.add(
                        (Pelicula) contenido);
            }

            else if (contenido
                    instanceof SerieDeTV) {

                series.add(
                        (SerieDeTV) contenido);
            }

            else if (contenido
                    instanceof Documental) {

                documentales.add(
                        (Documental) contenido);
            }
        }

        ArchivoPelicula.guardarPeliculas(
                "peliculas.csv",
                peliculas);

        ArchivoSerieTV.guardarSeries(
                "series.csv",
                series);

        ArchivoDocumental.guardarDocumentales(
                "documentales.csv",
                documentales);
    }
}