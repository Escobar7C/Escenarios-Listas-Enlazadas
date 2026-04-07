package co.edu.uniquindio.poo;

public class NodoJugador {

    String nombreJugador;
    int puntos;
    NodoJugador siguiente;
    NodoJugador anterior;

    public NodoJugador(String nombreJugador) {
        this.nombreJugador = nombreJugador;
        this.puntos = 0;
        this.siguiente = null;
        this.anterior = null;
    }
}