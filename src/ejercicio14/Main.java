package ejercicio14;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Proyecto proyecto = new Proyecto("Mi Documental", 45);
        
        EditorVideo editor = new EditorVideo();
        editor.exportar("MP4", proyecto);
    }
}




