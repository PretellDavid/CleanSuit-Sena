package com.cleansuite.controller;

import com.cleansuite.model.Task;
import com.cleansuite.model.TaskRepository;
import com.cleansuite.model.User;
import java.io.IOException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "BandejaTareasServlet", urlPatterns = {"/bandeja"})
public class BandejaTareasServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        User u = (sesion != null) ? (User) sesion.getAttribute("usuarioLogueado") : null;

        if (u == null) {
            // Si no hay sesión, lo mando al login
            response.sendRedirect("login");
            return;
        }

        String filtro = request.getParameter("filtro");

        List<Task> lista = TaskRepository.filtrarPorDocumentoYTexto(u.getDocumento(), filtro);

        request.setAttribute("listaTareas", lista);
        request.setAttribute("filtro", filtro);

        RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // También podría usarse POST para buscar; aquí simplemente reutilizamos la lógica de GET
        doGet(request, response);
    }
}
