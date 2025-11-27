package ejercicio01;
// Clase Pasaporte
public class Pasaporte {
    private String numero;
    private String fechaEmision;
    private Foto foto; // COMPOSICIÓN: la foto pertenece al pasaporte
    private Titular titular; // ASOCIACIÓN BIDIRECCIONAL
    
    public Pasaporte(String numero, String fechaEmision, Titular titular) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.titular = titular;
        // COMPOSICIÓN: creo la foto DENTRO del pasaporte
        this.foto = new Foto("foto_pasaporte.jpg", "JPG");
        // Establezco la relación bidireccional
        titular.setPasaporte(this);
    }
    
    // Getters y setters
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(String fechaEmision) { this.fechaEmision = fechaEmision; }
    public Foto getFoto() { return foto; }
    public Titular getTitular() { return titular; }
}
