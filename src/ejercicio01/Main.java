package ejercicio01;
// Clase Main para probar
public class Main {
    public static void main(String[] args) {
        Titular titular = new Titular("Juan Pérez", "12345678");
        Pasaporte pasaporte = new Pasaporte("AAA123456", "2024-01-15", titular);
        
        System.out.println("Titular: " + titular.getNombre());
        System.out.println("Pasaporte: " + pasaporte.getNumero());
        System.out.println("Foto formato: " + pasaporte.getFoto().getFormato());
    }
}
