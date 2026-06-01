package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uni1a.Temporada;

public class Temporadatest {

    @Test
    public void testCrearTemporada() {

        Temporada temporada =
                new Temporada(
                        1,
                        10);

        assertEquals(
                1,
                temporada.getNumero());

        assertEquals(
                10,
                temporada.getEpisodios());
    }
}