package ejercicio12;
// Clase Main
public class Main {
    public static void main(String[] args) {
        Contribuyente contribuyente = new Contribuyente("Sandra Gómez", "27-12345678-9");
        Impuesto impuesto = new Impuesto(10000.00, contribuyente);
        
        Calculadora calculadora = new Calculadora();
        calculadora.calcular(impuesto); // Usa el impuesto pero no lo guarda
    }
}

