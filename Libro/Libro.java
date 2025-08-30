package Libro;

public class Libro {
    // Atributos
    String titulo;
    String autor;
    int numPaginas;

    // Mostrar los datos
    public String mostrarDatos(){
        return "Titulo: " + titulo +", Autor: " + autor + ", Numero de paginas: " + numPaginas;
    }
}
