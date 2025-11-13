<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.cleansuite.model.Task" %>
<!DOCTYPE html>
<html>
<head>
    <title>CleanSuite - Bandeja de tareas</title>
</head>
<body>
    <h1>Bandeja de tareas</h1>

    <%
        String error = (String) request.getAttribute("error");
        String mensaje = (String) request.getAttribute("mensaje");
        String filtro = (String) request.getAttribute("filtro");
        List<Task> lista = (List<Task>) request.getAttribute("listaTareas");

        if (mensaje != null) {
    %>
        <p style="color:green;"><%= mensaje %></p>
    <%
        }
        if (error != null) {
    %>
        <p style="color:red;"><%= error %></p>
    <%
        }
    %>

    <h3>Buscar tareas</h3>
    <form action="bandeja" method="get">
        <label>Buscar por ID de tarea o nombre del responsable:</label>
        <input type="text" name="filtro" value="<%= (filtro != null ? filtro : "") %>" />
        <input type="submit" value="Buscar" />
    </form>

    <h3>Listado de tareas asignadas</h3>
    <table border="1" cellpadding="5" cellspacing="0">
        <tr>
            <th>ID</th>
            <th>Responsable</th>
            <th>Número de habitación</th>
            <th>Estado</th>
            <th>Acción</th>
        </tr>
        <%
            if (lista != null && !lista.isEmpty()) {
                for (Task t : lista) {
        %>
        <tr>
            <td><%= t.getId() %></td>
            <td><%= t.getResponsableNombre() %></td>
            <td><%= t.getNumeroHabitacion() %></td>
            <td><%= t.getEstado() %></td>
            <td>
                <form action="gestionTarea" method="get" style="display:inline;">
                    <input type="hidden" name="id" value="<%= t.getId() %>" />
                    <input type="submit" value="<%= t.isTomada() ? "Editar tarea" : "Tomar tarea" %>" />
                </form>
            </td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="5">No hay tareas para mostrar.</td>
        </tr>
        <%
            }
        %>
    </table>

    <p>
        <a href="home.jsp">Volver al inicio</a>
    </p>
</body>
</html>
