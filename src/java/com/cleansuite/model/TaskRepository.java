package com.cleansuite.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class TaskRepository {

    private static final HashMap<Integer, Task> tareas = new HashMap<>();
    private static int secuenciaId = 1;

    private static synchronized int generarId() {
        return secuenciaId++;
    }

    static {
        // Tareas de ejemplo para probar la bandeja
        crearTarea("123456", "Ana Torres", 101);
        crearTarea("123456", "Ana Torres", 102);
        crearTarea("789012", "Carlos Pérez", 201);
    }

    public static Task crearTarea(String documento, String nombre, int numeroHabitacion) {
        int id = generarId();
        Task t = new Task(id, documento, nombre, numeroHabitacion, "PENDIENTE");
        tareas.put(id, t);
        return t;
    }

    public static Task buscarPorId(int id) {
        return tareas.get(id);
    }

    public static void actualizar(Task tarea) {
        tareas.put(tarea.getId(), tarea);
    }

    public static List<Task> tareasPorDocumento(String documento) {
        List<Task> resultado = new ArrayList<>();
        for (Task t : tareas.values()) {
            if (t.getResponsableDocumento().equals(documento)) {
                resultado.add(t);
            }
        }
        // Orden simple por id
        Collections.sort(resultado, (a, b) -> Integer.compare(a.getId(), b.getId()));
        return resultado;
    }

    /**
     * Filtro por:
     *  - id exacto (si escriben un número)
     *  - nombre del responsable contiene el texto (si escriben letras)
     */
    public static List<Task> filtrarPorDocumentoYTexto(String documento, String filtro) {
        List<Task> base = tareasPorDocumento(documento);
        if (filtro == null || filtro.trim().isEmpty()) {
            return base;
        }

        String f = filtro.trim().toLowerCase();
        List<Task> filtradas = new ArrayList<>();

        for (Task t : base) {
            // Coincidencia exacta por ID
            if (String.valueOf(t.getId()).equals(filtro.trim())) {
                filtradas.add(t);
                continue;
            }
            // Coincidencia por nombre del responsable
            if (t.getResponsableNombre() != null &&
                    t.getResponsableNombre().toLowerCase().contains(f)) {
                filtradas.add(t);
            }
        }

        return filtradas;
    }
}
