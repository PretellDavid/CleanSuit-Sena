package com.cleansuite.controller;

import com.cleansuite.model.Task;
import com.cleansuite.model.TaskRepository;
import com.cleansuite.model.User;
import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "GestionTareaServlet", urlPatterns = {"/gestionTarea"})
public class GestionTareaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        User u = (sesion != null) ? (User) sesion.getAttribute("usuarioLogueado") : null;

        if (u == null) {
            response.sendRedirect("login");
            return;
        }

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            request.setAttribute("error", "No se especificó la tarea a gestionar.");
            RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
            rd.forward(request, response);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "El identificador de la tarea no es válido.");
            RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
            rd.forward(request, response);
            return;
        }

        Task tarea = TaskRepository.buscarPorId(id);
        if (tarea == null || !tarea.getResponsableDocumento().equals(u.getDocumento())) {
            request.setAttribute("error", "La tarea no existe o no pertenece al usuario actual.");
            RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
            rd.forward(request, response);
            return;
        }

        request.setAttribute("tarea", tarea);
        RequestDispatcher rd = request.getRequestDispatcher("gestionTarea.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        User u = (sesion != null) ? (User) sesion.getAttribute("usuarioLogueado") : null;

        if (u == null) {
            response.sendRedirect("login");
            return;
        }

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isEmpty()) {
            request.setAttribute("error", "No se especificó la tarea a gestionar.");
            RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
            rd.forward(request, response);
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idParam);
        } catch (NumberFormatException e) {
            request.setAttribute("error", "El identificador de la tarea no es válido.");
            RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
            rd.forward(request, response);
            return;
        }

        Task tarea = TaskRepository.buscarPorId(id);
        if (tarea == null || !tarea.getResponsableDocumento().equals(u.getDocumento())) {
            request.setAttribute("error", "La tarea no existe o no pertenece al usuario actual.");
            RequestDispatcher rd = request.getRequestDispatcher("bandeja.jsp");
            rd.forward(request, response);
            return;
        }

        // Parámetros desde el formulario
        String estado = request.getParameter("estado");
        boolean checkOut = request.getParameter("checkOut") != null;
        boolean servicio = request.getParameter("servicio") != null;
        boolean servicioCompleto = request.getParameter("servicioCompleto") != null;
        String observaciones = request.getParameter("observaciones");

        // Validaciones de negocio según SRS
        if (estado == null || estado.isEmpty()) {
            request.setAttribute("error", "Debe seleccionar un estado para la tarea.");
            request.setAttribute("tarea", tarea);
            RequestDispatcher rd = request.getRequestDispatcher("gestionTarea.jsp");
            rd.forward(request, response);
            return;
        }

        if ("FINALIZADO".equals(estado)) {
            // Para finalizar obligamos a marcar al menos una acción y escribir observaciones
            if (!checkOut && !servicio && !servicioCompleto) {
                request.setAttribute("error", "Para finalizar la tarea debe marcar al menos una acción realizada (check out / servicio / servicio completo).");
                request.setAttribute("tarea", tarea);
                RequestDispatcher rd = request.getRequestDispatcher("gestionTarea.jsp");
                rd.forward(request, response);
                return;
            }
            if (observaciones == null || observaciones.trim().isEmpty()) {
                request.setAttribute("error", "Para finalizar la tarea debe ingresar observaciones.");
                request.setAttribute("tarea", tarea);
                RequestDispatcher rd = request.getRequestDispatcher("gestionTarea.jsp");
                rd.forward(request, response);
                return;
            }
        }

        // Actualizar la tarea
        tarea.setEstado(estado);
        tarea.setCheckOut(checkOut);
        tarea.setServicio(servicio);
        tarea.setServicioCompleto(servicioCompleto);
        tarea.setObservaciones(observaciones != null ? observaciones : "");
        tarea.setTomada(true);

        TaskRepository.actualizar(tarea);

        request.setAttribute("mensaje", "Tarea guardada correctamente.");
        request.setAttribute("tarea", tarea);

        RequestDispatcher rd = request.getRequestDispatcher("gestionTarea.jsp");
        rd.forward(request, response);
    }
}
