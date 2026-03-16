package co.edu.poli.contexto1.modelo;

//Subclase concreta 1: hereda de SimuladorGravedad
public class SimuladorCentrifugo extends SimuladorGravedad {

 private double rpm;           // revoluciones por minuto
 private int    numeroBrazos;

 // Constructor
 public SimuladorCentrifugo(String id, String nombre, double capacidad,
                            double nivelGravedad, double rpm, int numeroBrazos) {
     super(id, nombre, capacidad, nivelGravedad, "CENTRÍFUGO");
     this.rpm          = rpm;
     this.numeroBrazos = numeroBrazos;
 }

 // Getters y setters
 public double getRpm()              { return rpm; }
 public void   setRpm(double rpm)    { this.rpm = rpm; }
 public int    getNumeroBrazos()     { return numeroBrazos; }
 public void   setNumeroBrazos(int n){ this.numeroBrazos = n; }

 // Sobreescritura de mostrarInfo() — polimorfismo en acción
 @Override
 public String mostrarInfo() {
     return "[SimuladorCentrífugo] " + getNombre()
          + " | " + nivelGravedad + "G"
          + " | " + rpm + " RPM"
          + " | Brazos: " + numeroBrazos;
 }

 // Sobrecarga de un método propio
 public void iniciarGiro() {
     System.out.println(getNombre() + ": iniciando giro libre.");
 }
 public void iniciarGiro(double velocidadObjetivo) {
     System.out.println(getNombre() + ": acelerando hasta "
                      + velocidadObjetivo + " RPM.");
 }

 @Override
 public void activar() {
     System.out.println("Activando centrífuga '" + getNombre()
                      + "' a " + rpm + " RPM — gravedad simulada: "
                      + nivelGravedad + "G");
 }

 @Override
 public String toString() {
     return "SimuladorCentrifugo{nombre='" + getNombre()
          + "', rpm=" + rpm + ", brazos=" + numeroBrazos + "}";
 }
}