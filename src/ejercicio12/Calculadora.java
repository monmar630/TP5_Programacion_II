package ejercicio12;
// Clase Calculadora
public class Calculadora {
    // NO tiene atributo Impuesto
    
    // DEPENDENCIA DE USO: usa Impuesto como parámetro, pero NO lo guarda
    public void calcular(Impuesto impuesto) {
        double recargo = impuesto.getMonto() * 0.21; // IVA 21%
        double total = impuesto.getMonto() + recargo;
        
        System.out.println("Contribuyente: " + impuesto.getContribuyente().getNombre());
        System.out.println("CUIL: " + impuesto.getContribuyente().getCuil());
        System.out.println("Monto base: $" + impuesto.getMonto());
        System.out.println("Recargo (21%): $" + recargo);
        System.out.println("Total a pagar: $" + total);
    }
}

