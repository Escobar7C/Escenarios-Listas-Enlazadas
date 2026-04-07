package co.edu.uniquindio.poo;

public class NodoCancion {
    String titulo;
    String interprete;
    NodoCancion siguiente;

    public NodoCancion(String titulo, String interprete) {
        this.titulo = titulo;
        this.interprete = interprete;
        this.siguiente = null;
    }
}