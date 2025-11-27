package ejercicio10;
// Clase CuentaBancaria
public class CuentaBancaria {
    private String cbu;
    private double saldo;
    private ClaveSeguridad clave; // COMPOSICIÓN
    private Titular titular; // ASOCIACIÓN BIDIRECCIONAL
    
    public CuentaBancaria(String cbu, double saldo, Titular titular) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.titular = titular;
        // COMPOSICIÓN: creo la clave DENTRO de la cuenta
        this.clave = new ClaveSeguridad("1234", "2024-10-28");
        titular.setCuenta(this); // Relación bidireccional
    }
    
    public String getCbu() { return cbu; }
    public void setCbu(String cbu) { this.cbu = cbu; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    public ClaveSeguridad getClave() { return clave; }
    public Titular getTitular() { return titular; }
}

 