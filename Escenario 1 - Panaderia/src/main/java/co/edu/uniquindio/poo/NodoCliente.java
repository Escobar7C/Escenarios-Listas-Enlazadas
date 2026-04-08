package co.edu.uniquindio.poo;

public class NodoCliente {
    private String nombreCliente;
    private int numeroTurno;
    private NodoCliente siguiente;

    public NodoCliente(String nombreCliente, int numeroTurno) {
        this.nombreCliente = nombreCliente;
        this.numeroTurno = numeroTurno;
        this.siguiente = null;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public NodoCliente getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCliente siguiente) {
        this.siguiente = siguiente;
    }
}