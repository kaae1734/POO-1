package Estudiante;

import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos datos del estudiante
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la matrícula: ");
        String matricula = sc.nextLine();

        System.out.print("Ingrese el promedio: ");
        double promedio = sc.nextDouble();

        // Creamos objeto estudiante
        Estudiante est = new Estudiante(nombre, matricula, promedio);

        // Mostramos datos
        System.out.println("\n--- Datos del Estudiante ---");
        System.out.println(est.mostrarDatos());

        // Verificamos si aprobó
        if (est.aprobo()) {
            System.out.println("El estudiante aprobó.");
        } else {
            System.out.println("El estudiante no aprobó.");
        }

        sc.close();
    }
}
