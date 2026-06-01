package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uni1a.Documental;
import uni1a.Investigador;

public class DocumentalTest {

    @Test
    public void testCrearDocumental() {

        Investigador investigador =
                new Investigador(
                        "Carl Sagan",
                        "Astronomía");

        Documental documental =
                new Documental(
                        "Cosmos",
                        45,
                        "Ciencia",
                        "Universo",
                        investigador);

        assertEquals(
                "Cosmos",
                documental.getTitulo());

        assertEquals(
                "Universo",
                documental.getTema());
    }
}
