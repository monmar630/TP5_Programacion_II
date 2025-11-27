package ejercicio07;
// Clase Vehiculo
public class Vehiculo {
    private String patente;
    private String modelo;
    private Motor motor; // AGREGACIÓN
    private Conductor conductor; // ASOCIACIÓN BIDIRECCIONAL
    
    public Vehiculo(String patente, String modelo, Motor motor, Conductor conductor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
        this.conductor = conductor;
        conductor.setConductor(this); // Relación bidireccional
    }
    
    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public Motor getMotor() { return motor; }
    public void setMotor(Motor motor) { this.motor = motor; }
    public Conductor getConductor() { return conductor; }
}


