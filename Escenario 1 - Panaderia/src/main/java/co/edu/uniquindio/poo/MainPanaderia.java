package co.edu.uniquindio.poo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// Prueba del sistema de turnos
public class MainPanaderia {
    public static void main(String[] args) {
        ColaTurnos cola = new ColaTurnos();

        System.out.println("SISTEMA DE TURNOS\n");

        cola.agregarCliente("Santifu");
        cola.agregarCliente("Luis Perez");
        cola.agregarCliente("Car loss");
        cola.agregarCliente("Pedro Diaz");

        cola.mostrarCola();

        cola.verSiguienteCliente();

        cola.atenderCliente();
        cola.atenderCliente();

        cola.mostrarCola();

        cola.buscarCliente("Car loss");
        cola.buscarCliente("Santifu");

        cola.agregarCliente("Jorge");

        cola.mostrarCola();
    }
}