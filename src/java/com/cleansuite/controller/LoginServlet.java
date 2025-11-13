package com.cleansuite.controller;

import com.cleansuite.model.User;
import com.cleansuite.model.UserRepository;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Muestra el formulario de login (uso de GET)
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Uso de POST y parámetros
        String documento = request.getParameter("documento");
        String password = request.getParameter("password");

        if (documento == null || documento.isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error", "Debe ingresar documento y contraseña.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        if (UserRepository.validarLogin(documento, password)) {
            User u = UserRepository.buscarPorDocumento(documento);

            // Guardar usuario en sesión
            HttpSession sesion = request.getSession();
            sesion.setAttribute("usuarioLogueado", u);

            // Ir a página de bienvenida
            request.getRequestDispatcher("home.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Documento o contraseña incorrectos.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}
