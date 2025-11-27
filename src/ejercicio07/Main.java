package ejercicio07;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Motor motor = new Motor("V8", "MOT987654");
        Conductor conductor = new Conductor("Luis Fernández", "B-1234567");
        Vehiculo vehiculo = new Vehiculo("ABC123", "Ford Mustang", motor, conductor);
        
        System.out.println("Conductor: " + conductor.getNombre());
        System.out.println("Vehículo: " + vehiculo.getModelo() + " - " + vehiculo.getPatente());
        System.out.println("Motor: " + vehiculo.getMotor().getTipo());
    }
}
