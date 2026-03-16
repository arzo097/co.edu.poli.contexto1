package co.edu.poli.contexto1.vista;

import co.edu.poli.contexto1.modelo.Simulador;
import co.edu.poli.contexto1.modelo.SimuladorCentrifugo;
import co.edu.poli.contexto1.modelo.SimuladorCuantico;
import co.edu.poli.contexto1.modelo.SimuladorMagnetico;

public class Principal {

    // =========================================================
    // PUNTO 2 — Método polimórfico que RECIBE un parámetro
    //           de tipo Simulador (supersuperclase)
    // =========================================================
    public static void procesarTurno(Simulador s) {
        System.out.println("-- Procesando turno para: " + s.getNombre());
        s.activar();
        System.out.println("   Info: " + s.mostrarInfo());
    }

    // =========================================================
    // PUNTO 2 — Método polimórfico que RETORNA tipo Simulador
    //           (supersuperclase), pero crea una subclase concreta
    // =========================================================
    public static Simulador crearSimuladorPorDefecto() {
        return new SimuladorCentrifugo(
                "SC-DEF", "CentrífugaDefault",
                50.0, 3.0, 1500.0, 4);
    }

    // =========================================================
    // MÉTODO MAIN
    // =========================================================
    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("  SISTEMA DE TURNOS — SIMULADORES");
        System.out.println("======================================\n");

        // -------------------------------------------------------
        // PUNTO 1 — Arreglo tipo supersuperclase (Simulador[])
        //           con 5 posiciones y 3 objetos de subclases
        // -------------------------------------------------------
        // PUNTO 3 — MAX_TURNOS es un atributo final (no cambia)
        System.out.println("Máximo de turnos permitidos (atributo final): "
                         + Simulador.MAX_TURNOS);

        Simulador[] simuladores = new Simulador[5]; // arreglo de supersuperclase

        simuladores[0] = new SimuladorCentrifugo(
                "SC-01", "Centrífuga Omega",
                80.0, 6.5, 3200.0, 6);

        simuladores[1] = new SimuladorMagnetico(
                "SM-01", "MagField Alpha",
                60.0, 4.2, 12.5, "Superconductora");

        simuladores[2] = new SimuladorCuantico(
                "SQ-01", "Quantum Zero",
                40.0, 2.8, "SUPERPOSICIÓN", 128);

        // posiciones 3 y 4 vacías (null) — multiplicidad 0..*
        simuladores[3] = null;
        simuladores[4] = null;

        // PUNTO 1 — Imprimir sobreescritura de mostrarInfo()
        System.out.println("\n--- PUNTO 1: Sobreescritura de mostrarInfo() ---");
        for (Simulador s : simuladores) {
            if (s != null) {
                System.out.println(s.mostrarInfo()); // polimorfismo + sobreescritura
            }
        }

        // -------------------------------------------------------
        // PUNTO 2 — Invocar ambos métodos polimórficos desde main
        // -------------------------------------------------------
        System.out.println("\n--- PUNTO 2: Métodos polimórficos ---");

        // Método que recibe parámetro tipo Simulador
        procesarTurno(simuladores[0]);
        procesarTurno(simuladores[1]);

        // Método que retorna tipo Simulador
        Simulador nuevo = crearSimuladorPorDefecto();
        System.out.println("Simulador creado por defecto: " + nuevo.mostrarInfo());

        // -------------------------------------------------------
        // PUNTO 3 — Demostración de método final (no sobreescribible)
        // -------------------------------------------------------
        System.out.println("\n--- PUNTO 3: Método final bloquearSimulador() ---");
        // PUNTO 3 — bloquearSimulador() es un método final en Simulador
        simuladores[0].bloquearSimulador();
        simuladores[1].bloquearSimulador();
        simuladores[2].bloquearSimulador();

        // PUNTO 3 — SimuladorCuantico es una clase final (no heredable)
        System.out.println("\n--- PUNTO 3: Clase final SimuladorCuantico ---");
        SimuladorCuantico sc = (SimuladorCuantico) simuladores[2];
        System.out.println("Instancia de clase final: " + sc.toString());

        // toString de varios objetos
        System.out.println("\n--- toString de los simuladores ---");
        for (Simulador s : simuladores) {
            if (s != null) System.out.println(s.toString());
        }

        // Método static
        System.out.println("\nTotal simuladores creados (static): "
                         + Simulador.getTotalSimuladores());
    }
}