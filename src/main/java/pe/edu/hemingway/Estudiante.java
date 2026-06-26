package pe.edu.hemingway;

public class Estudiante {

    private String nombre;
    private int edad;
    private double promedio;

    public Estudiante(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if (edad < 5 || edad > 18) {
            throw new IllegalArgumentException("La edad debe estar entre 5 y 18 años");
        }
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = 0.0;
    }

    public void registrarNota(double nota) {
        if (nota < 0 || nota > 20) {
            throw new IllegalArgumentException("La nota debe estar entre 0 y 20");
        }
        this.promedio = nota;
    }

    public String obtenerEstado() {
        if (promedio >= 14) return "Aprobado";
        if (promedio >= 11) return "En proceso";
        return "Desaprobado";
    }

    public String getNombre() { return nombre; }
    public int getEdad()      { return edad; }
    public double getPromedio() { return promedio; }
}
