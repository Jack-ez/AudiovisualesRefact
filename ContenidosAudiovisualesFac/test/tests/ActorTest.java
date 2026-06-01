package tests;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import uni1a.Actor;

public class ActorTest {

    @Test
    public void testCrearActor() {

        Actor actor =
                new Actor(
                        "Tom Hanks",
                        65);

        assertEquals(
                "Tom Hanks",
                actor.getNombre());

        assertEquals(
                65,
                actor.getEdad());
    }
}
