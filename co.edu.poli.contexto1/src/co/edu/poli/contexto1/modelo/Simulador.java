package co.edu.poli.contexto1.modelo;

//Supersuperclase abstracta del sistema
public abstract class Simulador {

 // Atributo final: no se puede cambiar (punto 3)
 public static final int MAX_TURNOS = 10;

 // Atributos con distintas visibilidades
 private   String id;
 protected String nombre;
 protected double capacidad;
 private   static int totalSimuladores = 0; // modificador static

 // Método constructor
 public Simulador(String id, String nombre, double capacidad) {
     this.id        = id;
     this.nombre    = nombre;
     this.capacidad = capacidad;
     totalSimuladores++;
 }

 // Sobrecarga del constructor (overloading)
 public Simulador(String id, String nombre) {
     this(id, nombre, 100.0);
 }

 // Métodos de acceso (getters y setters)
 public String getId()               { return id; }
 public void   setId(String id)      { this.id = id; }
 public String getNombre()           { return nombre; }
 public void   setNombre(String n)   { this.nombre = n; }
 public double getCapacidad()        { return capacidad; }
 public void   setCapacidad(double c){ this.capacidad = c; }

 // Método static: pertenece a la clase, no a una instancia
 public static int getTotalSimuladores() { return totalSimuladores; }

 // Método que será sobreescrito en subclases (sobreescritura)
 public String mostrarInfo() {
     return "[Simulador] ID: " + id + " | Nombre: " + nombre
          + " | Capacidad: " + capacidad;
 }

 // Método toString
 @Override
 public String toString() {
     return "Simulador{id='" + id + "', nombre='" + nombre
          + "', capacidad=" + capacidad + "}";
 }

 // Método final: no puede ser sobreescrito por ninguna subclase (punto 3)
 public final void bloquearSimulador() {
     System.out.println(">> Simulador '" + nombre + "' BLOQUEADO. No acepta turnos.");
 }

 // Método abstracto que obliga a las subclases a implementarlo
 public abstract void activar();
}