package ejercicio10;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Titular titular = new Titular("Martín Torres", "33445566");
        CuentaBancaria cuenta = new CuentaBancaria("0000003100012345678901", 50000.00, titular);
        
        System.out.println("Titular: " + titular.getNombre());
        System.out.println("CBU: " + cuenta.getCbu());
        System.out.println("Saldo: $" + cuenta.getSaldo());
        System.out.println("Clave creada: " + cuenta.getClave().getUltimaModificacion());
    }
}

