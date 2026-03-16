package co.edu.poli.contexto1.modelo;

//CLASE FINAL: no puede ser heredada por ninguna otra clase (punto 3)
public final class SimuladorCuantico extends SimuladorGravedad {

 private String estadoCuantico;
 private int    qubitsActivos;

 // Constructor
 public SimuladorCuantico(String id, String nombre, double capacidad,
                          double nivelGravedad,
                          String estadoCuantico, int qubitsActivos) {
     super(id, nombre, capacidad, nivelGravedad, "CUÁNTICO");
     this.estadoCuantico = estadoCuantico;
     this.qubitsActivos  = qubitsActivos;
 }

 // Getters y setters
 public String getEstadoCuantico()              { return estadoCuantico; }
 public void   setEstadoCuantico(String estado) { this.estadoCuantico = estado; }
 public int    getQubitsActivos()               { return qubitsActivos; }
 public void   setQubitsActivos(int q)          { this.qubitsActivos = q; }

 // Sobreescritura de mostrarInfo()
 @Override
 public String mostrarInfo() {
     return "[SimuladorCuántico] " + getNombre()
          + " | " + nivelGravedad + "G"
          + " | Estado: " + estadoCuantico
          + " | Qubits: " + qubitsActivos;
 }

 @Override
 public void activar() {
     System.out.println("Activando cuántico '" + getNombre()
                      + "' — estado: " + estadoCuantico
                      + " | qubits: " + qubitsActivos);
 }

 @Override
 public String toString() {
     return "SimuladorCuantico{nombre='" + getNombre()
          + "', estado='" + estadoCuantico
          + "', qubits=" + qubitsActivos + "}";
 }
}