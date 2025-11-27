package ejercicio13;
// Clase CodigoQR
public class CodigoQR {
    private String valor;
    private Usuario usuario; // ASOCIACIÓN UNIDIRECCIONAL
    
    public CodigoQR(String valor, Usuario usuario) {
        this.valor = valor;
        this.usuario = usuario;
    }
    
    public String getValor() { return valor; }
    public void setValor(String valor) { this.valor = valor; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    
    public void mostrar() {
        System.out.println("╔════════════════════╗");
        System.out.println("║   CÓDIGO QR        ║");
        System.out.println("║   ████ ██ ████     ║");
        System.out.println("║   ██ ████ ██ ██    ║");
        System.out.println("║   ████ ██ ████     ║");
        System.out.println("╚════════════════════╝");
        System.out.println("Valor: " + valor);
        System.out.println("Usuario: " + usuario.getNombre());
    }
}


