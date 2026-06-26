package pe.edu.hemingway;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AsistenciaTest {

    @Test
    void registrarYConsultarAsistencia() {
        Asistencia a = new Asistencia();
        a.registrar("Juan", true);
        assertTrue(a.consultar("Juan"));
    }

    @Test
    void estudianteNoRegistradoRetornaFalse() {
        Asistencia a = new Asistencia();
        assertFalse(a.consultar("Desconocido"));
    }

    @Test
    void contarTotalPresentes() {
        Asistencia a = new Asistencia();
        a.registrar("Juan", true);
        a.registrar("Maria", false);
        a.registrar("Pedro", true);
        assertEquals(2, a.totalPresentes());
        assertEquals(3, a.totalRegistros());
    }

    @Test
    void nombreVacioLanzaExcepcion() {
        Asistencia a = new Asistencia();
        assertThrows(IllegalArgumentException.class, () -> a.registrar("", true));
    }
}
