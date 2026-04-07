package co.edu.uniquindio.poo;

public class ReproductorCircular {

    private NodoCancion ultimoNodo;
    private NodoCancion enReproduccion;
    private int cantidad;

    public ReproductorCircular() {
        ultimoNodo = null;
        enReproduccion = null;
        cantidad = 0;
    }

    // Insertar nueva canción
    public void insertarCancion(String titulo, String interprete) {
        NodoCancion nuevoNodo = new NodoCancion(titulo, interprete);

        if (ultimoNodo == null) {
            nuevoNodo.siguiente = nuevoNodo;
            ultimoNodo = nuevoNodo;
            enReproduccion = nuevoNodo;
        } else {
            nuevoNodo.siguiente = ultimoNodo.siguiente;
            ultimoNodo.siguiente = nuevoNodo;
            ultimoNodo = nuevoNodo;
        }

        cantidad++;
        System.out.println("Canción añadida: " + titulo + " - " + interprete);
    }

    // Pasar a la siguiente canción
    public void avanzarCancion() {
        if (listaVacia()) {
            System.out.println("No hay canciones disponibles.");
            return;
        }

        enReproduccion = enReproduccion.siguiente;
        System.out.println("Ahora suena: " + enReproduccion.titulo +
                " - " + enReproduccion.interprete);
    }

    // Eliminar canción por título
    public void eliminarCancion(String titulo) {
        if (listaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }

        NodoCancion inicio = ultimoNodo.siguiente;
        NodoCancion anterior = ultimoNodo;
        NodoCancion aux = inicio;

        for (int i = 0; i < cantidad; i++) {

            if (aux.titulo.equalsIgnoreCase(titulo)) {

                if (cantidad == 1) {
                    ultimoNodo = null;
                    enReproduccion = null;
                    cantidad = 0;
                    System.out.println("Lista vacía tras eliminar.");
                    return;
                }

                anterior.siguiente = aux.siguiente;

                if (aux == ultimoNodo) {
                    ultimoNodo = anterior;
                }

                if (aux == enReproduccion) {
                    enReproduccion = aux.siguiente;
                }

                cantidad--;
                System.out.println("Canción eliminada: " + titulo);
                return;
            }

            anterior = aux;
            aux = aux.siguiente;
        }

        System.out.println("No se encontró la canción.");
    }

    // Buscar canción
    public boolean buscarCancion(String titulo) {
        if (listaVacia()) return false;

        NodoCancion aux = ultimoNodo.siguiente;

        for (int i = 0; i < cantidad; i++) {
            if (aux.titulo.equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada: " + aux.titulo +
                        " - " + aux.interprete);
                return true;
            }
            aux = aux.siguiente;
        }

        System.out.println("Canción no encontrada.");
        return false;
    }

    // Mostrar canción actual
    public void mostrarActual() {
        if (listaVacia()) {
            System.out.println("No hay reproducción activa.");
            return;
        }

        System.out.println("Reproduciendo: " +
                enReproduccion.titulo + " - " + enReproduccion.interprete);
    }

    // Mostrar lista completa
    public void mostrarLista() {
        if (listaVacia()) {
            System.out.println("Lista sin canciones.");
            return;
        }

        System.out.println("\n--- Lista de reproducción ---");

        NodoCancion aux = ultimoNodo.siguiente;

        for (int i = 0; i < cantidad; i++) {

            String indicador = (aux == enReproduccion) ? " <-- actual" : "";

            System.out.println((i + 1) + ". " +
                    aux.titulo + " - " + aux.interprete + indicador);

            aux = aux.siguiente;
        }

        System.out.println("La reproducción es continua (circular)\n");
    }

    public boolean listaVacia() {
        return ultimoNodo == null;
    }

    public int totalCanciones() {
        return cantidad;
    }
}
