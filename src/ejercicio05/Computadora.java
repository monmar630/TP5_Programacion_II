package ejercicio05;
// Clase Computadora
public class Computadora {
    private String marca;
    private String numeroSerie;
    private PlacaMadre placaMadre; // COMPOSICIÓN
    private Propietario propietario; // ASOCIACIÓN BIDIRECCIONAL
    
    public Computadora(String marca, String numeroSerie, Propietario propietario) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.propietario = propietario;
        // COMPOSICIÓN: creo la placa madre DENTRO
        this.placaMadre = new PlacaMadre("ASUS Prime B450", "AMD B450");
        propietario.setComputadora(this); // Relación bidireccional
    }
    
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }
    public PlacaMadre getPlacaMadre() { return placaMadre; }
    public Propietario getPropietario() { return propietario; }
}
