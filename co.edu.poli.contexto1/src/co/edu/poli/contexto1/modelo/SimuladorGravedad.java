package co.edu.poli.contexto1.modelo;

//Superclase: hereda de Simulador (supersuperclase)
public class SimuladorGravedad extends Simulador {

 protected double nivelGravedad; // en G (g-force)
 protected String modoCalibracion;

 // Constructor
 public SimuladorGravedad(String id, String nombre, double capacidad,
                          double nivelGravedad, String modoCalibracion) {
     super(id, nombre, capacidad);
     this.nivelGravedad    = nivelGravedad;
     this.modoCalibracion  = modoCalibracion;
 }

 // Sobrecarga de constructor
 public SimuladorGravedad(String id, String nombre, double nivelGravedad) {
     super(id, nombre);
     this.nivelGravedad   = nivelGravedad;
     this.modoCalibracion = "ESTÁNDAR";
 }

 // Getters y setters
 public double getNivelGravedad()              { return nivelGravedad; }
 public void   setNivelGravedad(double g)      { this.nivelGravedad = g; }
 public String getModoCalibracion()            { return modoCalibracion; }
 public void   setModoCalibracion(String modo) { this.modoCalibracion = modo; }

 // Sobreescritura de mostrarInfo()
 @Override
 public String mostrarInfo() {
     return "[SimuladorGravedad] " + getNombre()
          + " | Gravedad: " + nivelGravedad + "G"
          + " | Calibración: " + modoCalibracion;
 }

 // Sobreescritura de toString
 @Override
 public String toString() {
     return "SimuladorGravedad{nombre='" + getNombre()
          + "', gravedad=" + nivelGravedad
          + ", calibración='" + modoCalibracion + "'}";
 }

 @Override
 public void activar() {
     System.out.println("Activando SimuladorGravedad: " + getNombre()
                      + " a " + nivelGravedad + "G");
 }
}