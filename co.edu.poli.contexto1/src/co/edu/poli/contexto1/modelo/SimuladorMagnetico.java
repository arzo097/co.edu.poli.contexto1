package co.edu.poli.contexto1.modelo;

//Subclase concreta 2: hereda de SimuladorGravedad
public class SimuladorMagnetico extends SimuladorGravedad {

 private double intensidadCampo; // en Tesla
 private String tipoBobina;

 // Constructor
 public SimuladorMagnetico(String id, String nombre, double capacidad,
                           double nivelGravedad,
                           double intensidadCampo, String tipoBobina) {
     super(id, nombre, capacidad, nivelGravedad, "MAGNÉTICO");
     this.intensidadCampo = intensidadCampo;
     this.tipoBobina      = tipoBobina;
 }

 // Getters y setters
 public double getIntensidadCampo()                { return intensidadCampo; }
 public void   setIntensidadCampo(double intensidad){ this.intensidadCampo = intensidad; }
 public String getTipoBobina()                     { return tipoBobina; }
 public void   setTipoBobina(String tipo)          { this.tipoBobina = tipo; }

 // Sobreescritura de mostrarInfo()
 @Override
 public String mostrarInfo() {
     return "[SimuladorMagnético] " + getNombre()
          + " | " + nivelGravedad + "G"
          + " | " + intensidadCampo + " T"
          + " | Bobina: " + tipoBobina;
 }

 // Sobrecarga de calibrar()
 public void calibrar() {
     System.out.println(getNombre() + ": calibración automática.");
 }
 public void calibrar(double tesla) {
     System.out.println(getNombre() + ": calibrando campo a " + tesla + " T.");
 }

 @Override
 public void activar() {
     System.out.println("Activando magnético '" + getNombre()
                      + "' — campo: " + intensidadCampo + " T");
 }

 @Override
 public String toString() {
     return "SimuladorMagnetico{nombre='" + getNombre()
          + "', campo=" + intensidadCampo + "T, bobina='" + tipoBobina + "'}";
 }
}