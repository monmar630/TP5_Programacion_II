package ejercicio02;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Bateria bateria = new Bateria("BT-500", 5000);
        Usuario usuario = new Usuario("María López", "87654321");
        Celular celular = new Celular("123456789012345", "Samsung", "Galaxy S21", bateria, usuario);
        
        System.out.println("Usuario: " + usuario.getNombre());
        System.out.println("Celular: " + celular.getMarca() + " " + celular.getModelo());
        System.out.println("Batería: " + celular.getBateria().getCapacidad() + " mAh");
    }
}
