package Coche;

public class Ejercicio1 {
    public static void main(String[] args) {
        // Creamos un objeto de la clase Coche
        Coche coche = new Coche();

        // Asignamos valores
        coche.marca = "RAM";
        coche.modelo = "TRX";
        coche.año = 2025;

        // Mostrar los datos del coche
        System.out.println(coche.mostrarDatos());
    }
}
