package ejercicio04;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Carlos Ruiz", "11223344");
        Banco banco = new Banco("Banco Nación", "30-12345678-9");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("1234-5678-9012-3456", "12/2028", cliente, banco);
        
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Tarjeta: " + tarjeta.getNumero());
        System.out.println("Banco: " + tarjeta.getBanco().getNombre());
    }
}

