package co.edu.uniquindio.poo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainPlaylist {

    public static void main(String[] args) {

        ReproductorCircular musica = new ReproductorCircular();

        System.out.println("/// REPRODUCTOR MUSICAL ///\n");

        musica.insertarCancion("Condenado al Exito", "Blessd");
        musica.insertarCancion("Sende", "Ryan Castro");
        musica.insertarCancion("Hubiera", "Crudo Means Raw");
        musica.insertarCancion("Tata", "Eladio Carrion");
        musica.insertarCancion("Normal", "Alcolirykoz");

        musica.mostrarLista();
        musica.mostrarActual();

        System.out.println("\nAvanzando canciones...");
        musica.avanzarCancion();
        musica.avanzarCancion();
        musica.avanzarCancion();

        musica.mostrarActual();

        System.out.println("\nEliminando canción...");
        musica.eliminarCancion("Hubiera");
        musica.mostrarLista();

        System.out.println("Buscando canciones...");
        musica.buscarCancion("Sende");
        musica.buscarCancion("Hubiera");

        System.out.println("\nPrueba de ciclo continuo:");
        for (int i = 0; i < 6; i++) {
            musica.avanzarCancion();
        }
    }
}