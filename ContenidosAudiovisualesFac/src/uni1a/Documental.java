package uni1a;

public class Documental extends ContenidoAudiovisual {

    private String tema;
    private Investigador investigador;

    public Documental(String titulo,
                      int duracionEnMinutos,
                      String genero,
                      String tema,
                      Investigador investigador) {

        super(titulo,
              duracionEnMinutos,
              genero);

        this.tema = tema;
        this.investigador = investigador;
    }

    public Investigador getInvestigador() {
        return investigador;
    }
    
    public void setInvestigador(
            Investigador investigador) {

        this.investigador = investigador;
    }
    
    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    @Override
    public void mostrarDetalles() {

        System.out.println("=== DOCUMENTAL ===");

        mostrarDatosBasicos();

        System.out.println("Tema: " + tema);

        mostrarInvestigador();

        System.out.println();
    }

    private void mostrarInvestigador() {

        System.out.println("Investigador:");

        investigador.mostrarInvestigador();
    }
}
