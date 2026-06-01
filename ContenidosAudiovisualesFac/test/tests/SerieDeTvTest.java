package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uni1a.SerieDeTV;

public class SerieDeTvTest {

    @Test
    public void testCrearSerie() {

        SerieDeTV serie =
                new SerieDeTV(
                        "Dark",
                        50,
                        "Ciencia Ficción",
                        3);

        assertEquals(
                "Dark",
                serie.getTitulo());

        assertEquals(
                3,
                serie.getNumeroTemporadas());
    }
}