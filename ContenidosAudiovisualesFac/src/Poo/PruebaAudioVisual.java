package Poo;

import controller.ControladorContenido;
import view.VistaContenido;

public class PruebaAudioVisual {

    public static void main(String[] args) {

        VistaContenido vista =
                new VistaContenido();

        ControladorContenido controlador =
                new ControladorContenido(vista);

        controlador.iniciar();
    }
}