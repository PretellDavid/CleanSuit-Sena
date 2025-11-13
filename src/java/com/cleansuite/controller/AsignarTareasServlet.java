package com.cleansuite.controller;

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

@WebServlet(name = "AsignarTareasServlet", urlPatterns = {"/asignarTareas"})
public class AsignarTareasServlet extends HttpServlet {

    private boolean esAdmin(HttpSession sesion) {
        if (sesion == null) {
            return false;
        }
        User u = (User) sesion.getAttribute("usuarioLogueado");
        return (u != null && "ADMIN".equalsIgnoreCase(u.getRol()));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (!esAdmin(sesion)) {
            request.setAttribute("error", "No tiene permisos para acceder al módulo Asignar tareas.");
            RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
            rd.forward(request, response);
            return;
        }

        RequestDispatcher rd = request.getRequestDispatcher("asignarTareas.jsp");
        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);

        if (!esAdmin(sesion)) {
            request.setAttribute("error", "No tiene permisos para asignar tareas.");
            RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
            rd.forward(request, response);
            return;
        }

        String documentoCol = request.getParameter("documentoColaborador");
        String nombreCol = request.getParameter("nombreColaborador");
        String cantidadStr = request.getParameter("cantidadHabitaciones");
        String listaHabitacionesStr = request.getParameter("listaHabitaciones");

        // Guardar campos para no perderlos si hay error
        request.setAttribute("documentoColaborador", documentoCol);
        request.setAttribute("nombreColaborador", nombreCol);
        request.setAttribute("cantidadHabitaciones", cantidadStr);
        request.setAttribute("listaHabitaciones", listaHabitacionesStr);

        if (documentoCol == null || documentoCol.trim().isEmpty()
                || nombreCol == null || nombreCol.trim().isEmpty()
                || cantidadStr == null || cantidadStr.trim().isEmpty()
                || listaHabitacionesStr == null || listaHabitacionesStr.trim().isEmpty()) {

            request.setAttribute("error", "Todos los campos son obligatorios para asignar tareas.");
            RequestDispatcher rd = request.getRequestDispatcher("asignarTareas.jsp");
            rd.forward(request, response);
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadStr.trim());
            if (cantidad <= 0) {
                throw new NumberFormatException("Cantidad <= 0");
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "La cantidad de habitaciones debe ser un número entero positivo.");
            RequestDispatcher rd = request.getRequestDispatcher("asignarTareas.jsp");
            rd.forward(request, response);
            return;
        }

        String[] habitacionesArray = listaHabitacionesStr.split(",");
        if (habitacionesArray.length != cantidad) {
            request.setAttribute("error", "El número de habitaciones listadas no coincide con la cantidad ingresada.");
            RequestDispatcher rd = request.getRequestDispatcher("asignarTareas.jsp");
            rd.forward(request, response);
            return;
        }

        int creadas = 0;

        for (String habStr : habitacionesArray) {
            habStr = habStr.trim();
            if (habStr.isEmpty()) continue;

            int numHab;
            try {
                numHab = Integer.parseInt(habStr);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "El valor de habitación '" + habStr + "' no es un número válido.");
                RequestDispatcher rd = request.getRequestDispatcher("asignarTareas.jsp");
                rd.forward(request, response);
                return;
            }

            TaskRepository.crearTarea(documentoCol.trim(), nombreCol.trim(), numHab);
            creadas++;
        }

        request.setAttribute("mensaje", "Se asignaron " + creadas + " tareas al colaborador " + nombreCol + " (" + documentoCol + ").");

        // Limpiar campos del formulario después de éxito
        request.setAttribute("documentoColaborador", "");
        request.setAttribute("nombreColaborador", "");
        request.setAttribute("cantidadHabitaciones", "");
        request.setAttribute("listaHabitaciones", "");

        RequestDispatcher rd = request.getRequestDispatcher("asignarTareas.jsp");
        rd.forward(request, response);
    }
}
