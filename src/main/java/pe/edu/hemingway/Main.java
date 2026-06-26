package pe.edu.hemingway;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema Escolar - IEP Ernest Hemingway ===");

        Estudiante e1 = new Estudiante("Juan Perez", 15);
        e1.registrarNota(16.5);
        System.out.println(e1.getNombre() + " - Estado: " + e1.obtenerEstado());

        Estudiante e2 = new Estudiante("Maria Lopez", 14);
        e2.registrarNota(10.0);
        System.out.println(e2.getNombre() + " - Estado: " + e2.obtenerEstado());

        Asistencia asistencia = new Asistencia();
        asistencia.registrar("Juan Perez", true);
        asistencia.registrar("Maria Lopez", false);
        System.out.println("Presentes hoy: " + asistencia.totalPresentes() + "/" + asistencia.totalRegistros());
    }
}
