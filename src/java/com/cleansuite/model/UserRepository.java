package com.cleansuite.model;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {

    private static final Map<String, User> usuarios = new ConcurrentHashMap<>();

    static {
        // Usuario administrador por defecto
        // Documento: 999999  |  Contraseña: 999999
        User admin = new User("Administrador CleanSuite", "999999", "999999", "ADMIN");
        usuarios.put(admin.getDocumento(), admin);
    }

    private UserRepository() {
        // Evitar instanciación
    }

    public static void agregarUsuario(User usuario) {
        usuarios.put(usuario.getDocumento(), usuario);
    }

    public static User buscarPorDocumento(String documento) {
        return usuarios.get(documento);
    }

    public static boolean validarLogin(String documento, String password) {
        User u = usuarios.get(documento);
        return u != null && u.getPassword().equals(password);
    }
}
