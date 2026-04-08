package co.edu.uniquindio.poo;

public class ColaTurnos {
    private NodoCliente frente;
    private NodoCliente fin;
    private int tamanio;
    private int contadorTurnos;

    public ColaTurnos() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
        this.contadorTurnos = 1;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public void agregarCliente(String nombreCliente) {
        NodoCliente nuevo = new NodoCliente(nombreCliente, contadorTurnos);
        contadorTurnos++;

        if (estaVacia()) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.setSiguiente(nuevo);
            fin = nuevo;
        }

        tamanio++;
        System.out.println("Cliente registrado: " + nombreCliente
                + " | Turno #" + nuevo.getNumeroTurno());
    }

    public NodoCliente atenderCliente() {
        if (estaVacia()) {
            System.out.println("No hay clientes en espera.");
            return null;
        }

        NodoCliente atendido = frente;
        frente = frente.getSiguiente();

        if (frente == null) {
            fin = null;
        }

        tamanio--;

        System.out.println("Atendiendo a: " + atendido.getNombreCliente()
                + " | Turno #" + atendido.getNumeroTurno());

        return atendido;
    }

    public void verSiguienteCliente() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return;
        }

        System.out.println("Siguiente cliente: " + frente.getNombreCliente()
                + " | Turno #" + frente.getNumeroTurno());
    }

    public boolean buscarCliente(String nombreCliente) {
        NodoCliente actual = frente;

        while (actual != null) {
            if (actual.getNombreCliente().equalsIgnoreCase(nombreCliente)) {
                System.out.println("Cliente encontrado: "
                        + actual.getNombreCliente()
                        + " | Turno #" + actual.getNumeroTurno());
                return true;
            }
            actual = actual.getSiguiente();
        }

        System.out.println("El cliente '" + nombreCliente + "' no está en la cola.");
        return false;
    }

    public void mostrarCola() {
        if (estaVacia()) {
            System.out.println("La cola está vacía.");
            return;
        }

        System.out.println("\nTurnos actuales en espera (" + tamanio + " clientes)");

        NodoCliente actual = frente;
        int posicion = 1;

        while (actual != null) {
            System.out.println(posicion + ". "
                    + actual.getNombreCliente()
                    + " | Turno #" + actual.getNumeroTurno());
            actual = actual.getSiguiente();
            posicion++;
        }

        System.out.println();
    }

    public int getTamanio() {
        return tamanio;
    }
}