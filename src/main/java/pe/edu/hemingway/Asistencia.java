package pe.edu.hemingway;

import java.util.HashMap;
import java.util.Map;

public class Asistencia {

    private Map<String, Boolean> registros = new HashMap<>();

    public void registrar(String nombreEstudiante, boolean asistio) {
        if (nombreEstudiante == null || nombreEstudiante.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        registros.put(nombreEstudiante, asistio);
    }

    public boolean consultar(String nombreEstudiante) {
        return registros.getOrDefault(nombreEstudiante, false);
    }

    public int totalPresentes() {
        return (int) registros.values().stream().filter(v -> v).count();
    }

    public int totalRegistros() {
        return registros.size();
    }
}
