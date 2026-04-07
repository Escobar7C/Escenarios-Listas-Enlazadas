package co.edu.uniquindio.poo;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainJuego {

    public static void main(String[] args) {

        MesaCircular partida = new MesaCircular();

        System.out.println("/// SIMULADOR DE TURNOS ///\n");

        // Nuevos nombres (más naturales de estudiante)
        partida.registrarJugador("Guevara");
        partida.registrarJugador("Torres");
        partida.registrarJugador("Vera");
        partida.registrarJugador("SantiFu");
        partida.registrarJugador("Andrés");

        partida.mostrarMesa();
        partida.estadoTurno();

        System.out.println("\nIniciando ronda...");
        partida.asignarPuntos(8);
        partida.pasarTurno();

        partida.asignarPuntos(12);
        partida.pasarTurno();

        partida.asignarPuntos(6);
        partida.pasarTurno();

        partida.asignarPuntos(15);
        partida.pasarTurno();

        partida.asignarPuntos(20);
        partida.pasarTurno();

        partida.mostrarMesa();

        System.out.println("Eliminando jugador en partida...");
        partida.eliminarJugador("Vera");
        partida.mostrarMesa();

        System.out.println("Probando retroceso de turno...");
        partida.turnoAnterior();
        partida.estadoTurno();

        System.out.println("\nConsultando jugadores...");
        partida.existeJugador("SantiFu");
        partida.existeJugador("Vera");

        System.out.println("\nVerificando continuidad del ciclo...");
        for (int i = 0; i < 5; i++) {
            partida.pasarTurno();
        }
    }
}