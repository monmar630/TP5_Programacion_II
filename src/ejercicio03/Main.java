package ejercicio03;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Autor autor = new Autor("Gabriel García Márquez", "Colombiana");
        Editorial editorial = new Editorial("Editorial Sudamericana", "Buenos Aires 123");
        Libro libro = new Libro("Cien años de soledad", "978-0307474728", autor, editorial);
        
        System.out.println("Libro: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor().getNombre());
        System.out.println("Editorial: " + libro.getEditorial().getNombre());
    }
}
