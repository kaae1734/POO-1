package CuentaBancaria;

import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Pedimos titular
        System.out.println("Ingrese el titular");
        String titular = sc.nextLine();

        //Creamos la cuenta con saldo 0
        CuentaBancaria cb = new CuentaBancaria(titular, 0);

        // Mostrar datos iniciales
        System.out.println(cb.mostrarDatos());

        // Hacer depositos
        System.out.println("Ingrese el monto a depositar: ");
        double deposito = sc.nextDouble();
        cb.depositar(deposito);

        // Hacer rtiros
        System.out.println("Ingrese el monto a retirar: ");
        double retiro = sc.nextDouble();
        cb.retirar(retiro);

        // Mostrar datos finales
        System.out.println(cb.mostrarDatos());

        sc.close();
    }
}
