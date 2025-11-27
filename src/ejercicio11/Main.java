package ejercicio11;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Artista artista = new Artista("The Beatles", "Rock");
        Cancion cancion = new Cancion("Hey Jude", artista);
        
        Reproductor reproductor = new Reproductor();
        reproductor.reproducir(cancion); // Usa la canción pero no la guarda
    }
}
