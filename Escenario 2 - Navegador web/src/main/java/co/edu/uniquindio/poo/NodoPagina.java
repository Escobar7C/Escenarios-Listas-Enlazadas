package co.edu.uniquindio.poo;

// Nodo que representa una página web
public class NodoPagina {
    String url;
    NodoPagina anterior;
    NodoPagina siguiente;

    public NodoPagina(String url) {
        this.url = url;
        this.anterior = null;
        this.siguiente = null;
    }
}