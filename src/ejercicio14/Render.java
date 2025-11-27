package ejercicio14;
// Clase Render
public class Render {
    private String formato;
    private Proyecto proyecto; // ASOCIACIÓN UNIDIRECCIONAL
    
    public Render(String formato, Proyecto proyecto) {
        this.formato = formato;
        this.proyecto = proyecto;
    }
    
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    public Proyecto getProyecto() { return proyecto; }
    public void setProyecto(Proyecto proyecto) { this.proyecto = proyecto; }
    
    public void procesar() {
        System.out.println(" Procesando render...");
        System.out.println("Proyecto: " + proyecto.getNombre());
        System.out.println("Duración: " + proyecto.getDuracionMin() + " minutos");
        System.out.println("Formato: " + formato);
        System.out.println("✅ Render completado!");
    }
}

