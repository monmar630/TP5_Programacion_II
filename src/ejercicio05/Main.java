package ejercicio05;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Propietario propietario = new Propietario("Ana Silva", "99887766");
        Computadora computadora = new Computadora("HP", "SN123456789", propietario);
        
        System.out.println("Propietario: " + propietario.getNombre());
        System.out.println("Computadora: " + computadora.getMarca());
        System.out.println("Placa Madre: " + computadora.getPlacaMadre().getModelo());
    }
}

