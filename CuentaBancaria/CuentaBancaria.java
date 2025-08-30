package CuentaBancaria;

public class CuentaBancaria {
    // Atributos
    String titular;
    double saldo;

    // Constructor
    public CuentaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    // Metodo para mostrar datos
    public String mostrarDatos(){
        return "Titular: " + titular + "\nSaldo: " + saldo;
    }

    // Depositar
    public void depositar(double monto){
        if (monto >= 0){
            saldo += monto;
            System.out.println("Deposito exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("El monto debe de ser mayor a 0.");
        }
    }

    // Retirar
    public void retirar(double monto){
        if (monto > 0 && monto <= saldo){
            saldo -= monto;
            System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}
