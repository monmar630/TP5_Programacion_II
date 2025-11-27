package ejercicio13;
// Clase GeneradorQR
public class GeneradorQR {
    // NO tiene atributo CodigoQR
    
    // DEPENDENCIA DE CREACIÓN: CREA un CodigoQR dentro del método, pero NO lo guarda
    public void generar(String valor, Usuario usuario) {
        // Aquí CREO el objeto dentro del método
        CodigoQR codigoQR = new CodigoQR(valor, usuario);
        
        System.out.println("✅ Generando código QR...");
        codigoQR.mostrar();
        // El objeto CodigoQR existe solo dentro de este método
        // No lo guardo como atributo
    }
}


