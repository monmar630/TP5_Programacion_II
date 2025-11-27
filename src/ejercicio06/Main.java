package ejercicio06;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Pedro Gómez", "261-1234567");
        Mesa mesa = new Mesa(5, 4);
        Reserva reserva = new Reserva("2024-11-15", "20:30", cliente, mesa);
        
        System.out.println("Reserva a nombre de: " + reserva.getCliente().getNombre());
        System.out.println("Fecha: " + reserva.getFecha() + " - Hora: " + reserva.getHora());
        System.out.println("Mesa número: " + reserva.getMesa().getNumero());
    }
}


