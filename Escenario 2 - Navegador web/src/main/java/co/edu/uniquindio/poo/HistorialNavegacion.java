package co.edu.uniquindio.poo;

// Lista doblemente enlazada para historial
public class HistorialNavegacion {
    private NodoPagina inicio;
    private NodoPagina fin;
    private NodoPagina actual;
    private int tamaño;

    public HistorialNavegacion() {
        inicio = null;
        fin = null;
        actual = null;
        tamaño = 0;
    }

    // Verifica si está vacío
    public boolean estaVacio() {
        return actual == null;
    }

    // Visita nueva página
    public void visitar(String url) {
        NodoPagina nuevo = new NodoPagina(url);

        if (estaVacio()) {
            inicio = nuevo;
            fin = nuevo;
            actual = nuevo;
            tamaño++;
            System.out.println("Visitando: " + url);
            return;
        }

        // Elimina páginas futuras
        if (actual.siguiente != null) {
            NodoPagina aux = actual.siguiente;

            while (aux != null) {
                NodoPagina sig = aux.siguiente;
                aux.anterior = null;
                aux.siguiente = null;
                aux = sig;
                tamaño--;
            }

            actual.siguiente = null;
            fin = actual;
        }

        actual.siguiente = nuevo;
        nuevo.anterior = actual;
        actual = nuevo;
        fin = nuevo;
        tamaño++;

        System.out.println("Visitando: " + url);
    }

    // Retrocede
    public void retroceder() {
        if (estaVacio() || actual.anterior == null) {
            System.out.println("No hay página anterior.");
            return;
        }

        actual = actual.anterior;
        System.out.println("Retrocediendo a: " + actual.url);
    }

    // Avanza
    public void avanzar() {
        if (estaVacio() || actual.siguiente == null) {
            System.out.println("No hay página siguiente.");
            return;
        }

        actual = actual.siguiente;
        System.out.println("Avanzando a: " + actual.url);
    }

    // Elimina página actual
    public void eliminarActual() {
        if (estaVacio()) {
            System.out.println("Historial vacío.");
            return;
        }

        NodoPagina eliminar = actual;

        if (inicio == fin) {
            inicio = fin = actual = null;
        } else if (eliminar == inicio) {
            inicio = eliminar.siguiente;
            inicio.anterior = null;
            actual = inicio;
        } else if (eliminar == fin) {
            fin = eliminar.anterior;
            fin.siguiente = null;
            actual = fin;
        } else {
            eliminar.anterior.siguiente = eliminar.siguiente;
            eliminar.siguiente.anterior = eliminar.anterior;
            actual = eliminar.anterior;
        }

        tamaño--;
        System.out.println("Página eliminada.");
    }

    // Busca URL
    public boolean buscar(String url) {
        NodoPagina aux = inicio;

        while (aux != null) {
            if (aux.url.equalsIgnoreCase(url)) {
                System.out.println("URL encontrada.");
                return true;
            }
            aux = aux.siguiente;
        }

        System.out.println("URL no encontrada.");
        return false;
    }

    // Muestra página actual
    public void mostrarActual() {
        if (estaVacio()) {
            System.out.println("No hay página.");
            return;
        }

        System.out.println("\nActual: " + actual.url);
        System.out.println("Anterior: " +
                (actual.anterior != null ? actual.anterior.url : "ninguna"));
        System.out.println("Siguiente: " +
                (actual.siguiente != null ? actual.siguiente.url : "ninguna"));
        System.out.println();
    }

    // Muestra todo el historial
    public void mostrar() {
        if (inicio == null) {
            System.out.println("Historial vacío.");
            return;
        }

        System.out.println("\nHistorial (" + tamaño + ")");

        NodoPagina aux = inicio;
        int i = 1;

        while (aux != null) {
            String marca = (aux == actual) ? " <- actual" : "";
            System.out.println(i + ". " + aux.url + marca);
            aux = aux.siguiente;
            i++;
        }

        System.out.println();
    }

    public int getTamaño() {
        return tamaño;
    }
}