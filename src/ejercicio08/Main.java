package ejercicio08;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("Laura Martínez", "laura@email.com");
        Documento documento = new Documento("Contrato de trabajo", "Contenido del contrato...", usuario);
        
        System.out.println("Documento: " + documento.getTitulo());
        System.out.println("Firmado por: " + documento.getFirma().getUsuario().getNombre());
        System.out.println("Hash: " + documento.getFirma().getCodigoHash());
    }
}

