package ejercicio14;
// Clase EditorVideo
public class EditorVideo {
    // NO tiene atributo Render
    
    // DEPENDENCIA DE CREACIÓN: CREA un Render dentro del método, pero NO lo guarda
    public void exportar(String formato, Proyecto proyecto) {
        System.out.println("Iniciando exportación...");
        
        // Aquí CREO el objeto Render dentro del método
        Render render = new Render(formato, proyecto);
        render.procesar();
        
        System.out.println("Archivo exportado: " + proyecto.getNombre() + "." + formato);
        // El objeto Render existe solo dentro de este método
        // No lo guardo como atributo
    }
}
