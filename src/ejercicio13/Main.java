package ejercicio13;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Carla Méndez", "carla@email.com");
        
        GeneradorQR generador = new GeneradorQR();
        generador.generar("https://www.ejemplo.com/perfil/carla", usuario);
    }
}
