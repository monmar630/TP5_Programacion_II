package ejercicio08;
// Clase Documento
public class Documento {
    private String titulo;
    private String contenido;
    private FirmaDigital firma; // COMPOSICIÓN
    
    public Documento(String titulo, String contenido, Usuario usuario) {
        this.titulo = titulo;
        this.contenido = contenido;
        // COMPOSICIÓN: creo la firma DENTRO del documento
        this.firma = new FirmaDigital("HASH123ABC", "2024-10-28", usuario);
    }
    
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    public FirmaDigital getFirma() { return firma; }
}

