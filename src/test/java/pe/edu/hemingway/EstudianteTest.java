package pe.edu.hemingway;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstudianteTest {

    @Test
    void crearEstudianteValido() {
        Estudiante e = new Estudiante("Ana Torres", 13);
        assertEquals("Ana Torres", e.getNombre());
        assertEquals(13, e.getEdad());
    }

    @Test
    void nombreVacioLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante("", 12));
    }

    @Test
    void edadFueraDeRangoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Estudiante("Luis", 3));
        assertThrows(IllegalArgumentException.class, () -> new Estudiante("Luis", 20));
    }

    @Test
    void notaAprobadaRetornaEstadoCorrecto() {
        Estudiante e = new Estudiante("Carlos", 15);
        e.registrarNota(17.0);
        assertEquals("Aprobado", e.obtenerEstado());
    }

    @Test
    void notaDesaprobadaRetornaEstadoCorrecto() {
        Estudiante e = new Estudiante("Rosa", 16);
        e.registrarNota(9.0);
        assertEquals("Desaprobado", e.obtenerEstado());
    }

    @Test
    void notaEnProcesoRetornaEstadoCorrecto() {
        Estudiante e = new Estudiante("Pedro", 14);
        e.registrarNota(12.0);
        assertEquals("En proceso", e.obtenerEstado());
    }

    @Test
    void notaFueraDeRangoLanzaExcepcion() {
        Estudiante e = new Estudiante("Sofia", 13);
        assertThrows(IllegalArgumentException.class, () -> e.registrarNota(21.0));
        assertThrows(IllegalArgumentException.class, () -> e.registrarNota(-1.0));
    }
}
