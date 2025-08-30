package Libro;

public class Ejercicio2 {
    public static void main(String[] args) {
        // Crear una clase con libro
        Libro libro = new Libro();

        // Asignamos valores
        libro.titulo = "Descubre el poder del ENFOQUE para alcanzar tus metas";
        libro.autor = "Bryan Tracy";
        libro.numPaginas = 118;

        // Mostrar datos
        System.out.println(libro.mostrarDatos());
    }
}
