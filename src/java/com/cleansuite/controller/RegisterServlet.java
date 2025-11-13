package com.cleansuite.controller;

import com.cleansuite.model.User;
import com.cleansuite.model.UserRepository;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "RegisterServlet", urlPatterns = {"/registro"})
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Muestra el formulario de registro (uso de GET)
        request.getRequestDispatcher("registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Uso de POST y parámetros
        String nombre = request.getParameter("nombreCompleto");
        String documento = request.getParameter("documento");
        String password = request.getParameter("password");

        // Validaciones básicas
        if (nombre == null || nombre.isEmpty()
                || documento == null || documento.isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error", "Todos los campos son obligatorios.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        // Regla de negocio: contraseña = documento
        if (!password.equals(documento)) {
            request.setAttribute("error", "La contraseña debe ser igual al documento de identidad.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        // Verificar si ya existe
        if (UserRepository.buscarPorDocumento(documento) != null) {
            request.setAttribute("error", "Ya existe un usuario registrado con ese documento.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        // Crear y guardar usuario (rol COLABORADOR por defecto)
        User nuevo = new User(nombre, documento, password);
        UserRepository.agregarUsuario(nuevo);

        // Mensaje para el login
        request.setAttribute("mensaje", "Registro exitoso. Ahora puede iniciar sesión.");
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
