package ejercicio11;
// Clase Reproductor
public class Reproductor {
    // NO tiene atributo Cancion (eso es lo importante de la dependencia de uso)
    
    // DEPENDENCIA DE USO: usa Cancion como parámetro, pero NO la guarda
    public void reproducir(Cancion cancion) {
        System.out.println("🎵 Reproduciendo: " + cancion.getTitulo());
        System.out.println("Artista: " + cancion.getArtista().getNombre());
        System.out.println("Género: " + cancion.getArtista().getGenero());
    }
}

