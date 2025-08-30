package Estudiante;

public class Estudiante {
    // Atributos
    String nombre;
    String matricula;
    double promedio;

    //Constructor
    public Estudiante(String nombre, String matricula, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    // Mostrar datos
    public String mostrarDatos(){
        return "Nombre: " + nombre + "\nMatricula: " + matricula + "\nPromedio: " + promedio;
    }

    // Verificacion
    public boolean aprobo(){
        return promedio >= 70;
    }
}
