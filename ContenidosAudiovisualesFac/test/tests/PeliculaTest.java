package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uni1a.Pelicula;

public class PeliculaTest {

    @Test
    public void testCrearPelicula() {

        Pelicula pelicula =
                new Pelicula(
                        "Avatar",
                        120,
                        "Acción",
                        "Disney");

        assertEquals(
                "Avatar",
                pelicula.getTitulo());

        assertEquals(
                "Disney",
                pelicula.getEstudio());
    }
}
