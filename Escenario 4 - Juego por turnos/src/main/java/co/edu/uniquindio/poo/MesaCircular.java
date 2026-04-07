package co.edu.uniquindio.poo;

public class MesaCircular {

    private NodoJugador turnoActual;
    private int totalJugadores;

    public MesaCircular() {
        turnoActual = null;
        totalJugadores = 0;
    }

    // Registrar jugador
    public void registrarJugador(String nombre) {

        NodoJugador nuevo = new NodoJugador(nombre);

        if (turnoActual == null) {
            nuevo.siguiente = nuevo;
            nuevo.anterior = nuevo;
            turnoActual = nuevo;
        } else {
            NodoJugador ultimo = turnoActual.anterior;

            ultimo.siguiente = nuevo;
            nuevo.anterior = ultimo;
            nuevo.siguiente = turnoActual;
            turnoActual.anterior = nuevo;
        }

        totalJugadores++;
        System.out.println("Se une a la partida: " + nombre);
    }

    // Pasar turno adelante
    public void pasarTurno() {
        if (vacia()) {
            System.out.println("No hay jugadores en la mesa.");
            return;
        }

        turnoActual = turnoActual.siguiente;
        System.out.println("Turno activo -> " + turnoActual.nombreJugador);
    }

    // Retroceder turno
    public void turnoAnterior() {
        if (vacia()) {
            System.out.println("No hay jugadores en la mesa.");
            return;
        }

        turnoActual = turnoActual.anterior;
        System.out.println("Regresando turno a -> " + turnoActual.nombreJugador);
    }

    // Eliminar jugador específico
    public void eliminarJugador(String nombre) {

        if (vacia()) {
            System.out.println("No hay jugadores para eliminar.");
            return;
        }

        NodoJugador aux = turnoActual;

        for (int i = 0; i < totalJugadores; i++) {

            if (aux.nombreJugador.equalsIgnoreCase(nombre)) {

                if (totalJugadores == 1) {
                    turnoActual = null;
                    totalJugadores = 0;
                    System.out.println("Se eliminó el último jugador.");
                    return;
                }

                aux.anterior.siguiente = aux.siguiente;
                aux.siguiente.anterior = aux.anterior;

                if (aux == turnoActual) {
                    turnoActual = aux.siguiente;
                }

                totalJugadores--;
                System.out.println("Jugador eliminado: " + nombre);
                return;
            }

            aux = aux.siguiente;
        }

        System.out.println("No existe ese jugador en la partida.");
    }

    // Agregar puntos al turno actual
    public void asignarPuntos(int pts) {
        if (vacia()) return;

        turnoActual.puntos += pts;
        System.out.println(turnoActual.nombreJugador +
                " gana " + pts + " puntos. Total: " + turnoActual.puntos);
    }

    // Buscar jugador
    public boolean existeJugador(String nombre) {

        if (vacia()) return false;

        NodoJugador aux = turnoActual;

        for (int i = 0; i < totalJugadores; i++) {

            if (aux.nombreJugador.equalsIgnoreCase(nombre)) {
                System.out.println("Jugador localizado: " +
                        aux.nombreJugador + " | Puntaje: " + aux.puntos);
                return true;
            }

            aux = aux.siguiente;
        }

        System.out.println("Jugador no encontrado.");
        return false;
    }

    // Mostrar turno actual con vecinos
    public void estadoTurno() {
        if (vacia()) {
            System.out.println("No hay turno activo.");
            return;
        }

        System.out.println("\nJugador en turno: " + turnoActual.nombreJugador +
                " (" + turnoActual.puntos + " pts)");
        System.out.println("Anterior: " + turnoActual.anterior.nombreJugador);
        System.out.println("Siguiente: " + turnoActual.siguiente.nombreJugador);
    }

    // Mostrar todos los jugadores
    public void mostrarMesa() {

        if (vacia()) {
            System.out.println("Mesa vacía.");
            return;
        }

        System.out.println("\n=== ESTADO DE LA PARTIDA ===");

        NodoJugador aux = turnoActual;

        for (int i = 0; i < totalJugadores; i++) {

            String marca = (aux == turnoActual) ? " <-- en turno" : "";

            System.out.println("- " + aux.nombreJugador +
                    " | puntos: " + aux.puntos + marca);

            aux = aux.siguiente;
        }

        System.out.println("Ciclo activo entre jugadores\n");
    }

    public boolean vacia() {
        return turnoActual == null;
    }
}