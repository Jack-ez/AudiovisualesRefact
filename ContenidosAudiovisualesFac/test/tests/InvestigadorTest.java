package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uni1a.Investigador;

public class InvestigadorTest {

    @Test
    public void testCrearInvestigador() {

        Investigador investigador =
                new Investigador(
                        "Carl Sagan",
                        "Astronomía");

        assertNotNull(
                investigador);
    }
}
