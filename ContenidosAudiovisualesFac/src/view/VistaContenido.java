package view;

import java.util.Scanner;

public class VistaContenido {

    private Scanner scanner =
            new Scanner(System.in);

    public void mostrarMenu() {

        System.out.println("\n===== CONTENIDO AUDIOVISUAL =====");
        System.out.println("1. Mostrar contenidos");
        System.out.println("2. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public int leerOpcion() {
        return scanner.nextInt();
    }

    public void mostrarMensaje(
            String mensaje) {

        System.out.println(mensaje);
    }
}