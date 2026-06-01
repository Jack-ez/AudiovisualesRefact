package uni1a;

import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {

    private int numeroTemporadas;

    private List<Temporada> temporadas =
            new ArrayList<>();

    public SerieDeTV(String titulo,
                     int duracionEnMinutos,
                     String genero,
                     int numeroTemporadas) {

        super(titulo,
              duracionEnMinutos,
              genero);

        this.numeroTemporadas =
                numeroTemporadas;
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }
    
    public void agregarTemporada(
            Temporada temporada) {

        temporadas.add(temporada);
    }

    @Override
    public void mostrarDetalles() {

        System.out.println(
                "=== SERIE DE TV ===");

        mostrarDatosBasicos();

        System.out.println(
                "Número de temporadas: "
                        + numeroTemporadas);

        mostrarTemporadas();

        System.out.println();
    }

    private void mostrarTemporadas() {

        System.out.println("Temporadas:");

        for (Temporada temporada : temporadas) {

            temporada.mostrarTemporada();
        }
    }
}
