package co.edu.uniquindio.poo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// Prueba del historial
public class MainHistorialNavegacion {
    public static void main(String[] args) {
        HistorialNavegacion historial = new HistorialNavegacion();

        System.out.println("HISTORIAL\n");

        historial.visitar("google.com");
        historial.visitar("wikipedia.org");
        historial.visitar("github.com");

        historial.mostrar();
        historial.mostrarActual();

        historial.retroceder();
        historial.mostrarActual();

        historial.avanzar();
        historial.mostrarActual();

        historial.visitar("openai.com");
        historial.mostrar();

        historial.buscar("github.com");

        historial.eliminarActual();
        historial.mostrar();
    }
}