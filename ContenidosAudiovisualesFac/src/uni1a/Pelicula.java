package uni1a;

import java.util.ArrayList;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {

    private String estudio;

    private List<Actor> actores =
            new ArrayList<>();

    public Pelicula(String titulo,
                    int duracionEnMinutos,
                    String genero,
                    String estudio) {

        super(titulo,
              duracionEnMinutos,
              genero);

        this.estudio = estudio;
    }

    public String getEstudio() {
        return estudio;
    }
    
    public void agregarActor(Actor actor) {
        actores.add(actor);
    }

    @Override
    public void mostrarDetalles() {

        System.out.println("=== PELÍCULA ===");

        mostrarDatosBasicos();

        System.out.println(
                "Estudio: " + estudio);

        mostrarActores();

        System.out.println();
    }

    private void mostrarActores() {

        System.out.println("Actores:");

        for (Actor actor : actores) {
            actor.mostrarActor();
        }
    }
}
