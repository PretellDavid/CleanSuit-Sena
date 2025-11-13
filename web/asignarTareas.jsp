<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="com.cleansuite.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>CleanSuite - Asignar tareas</title>
</head>
<body>
    <%
        User usuarioLogueado = (User) session.getAttribute("usuarioLogueado");
        if (usuarioLogueado == null || !"ADMIN".equalsIgnoreCase(usuarioLogueado.getRol())) {
    %>
        <p style="color:red;">No tiene permisos para acceder a esta página.</p>
        <p><a href="home.jsp">Volver al inicio</a></p>
    </body>
</html>
    <%
        return;
        }

        String error = (String) request.getAttribute("error");
        String mensaje = (String) request.getAttribute("mensaje");

        String documentoColaborador = (String) request.getAttribute("documentoColaborador");
        String nombreColaborador = (String) request.getAttribute("nombreColaborador");
        String cantidadHabitaciones = (String) request.getAttribute("cantidadHabitaciones");
        String listaHabitaciones = (String) request.getAttribute("listaHabitaciones");

        if (documentoColaborador == null) documentoColaborador = "";
        if (nombreColaborador == null) nombreColaborador = "";
        if (cantidadHabitaciones == null) cantidadHabitaciones = "";
        if (listaHabitaciones == null) listaHabitaciones = "";
    %>

    <h1>Asignar tareas - CleanSuite</h1>
    <p>Usuario: <strong><%= usuarioLogueado.getNombreCompleto() %></strong> (Rol: <%= usuarioLogueado.getRol() %>)</p>

    <%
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

    <h3>Formulario de asignación</h3>
    <form action="asignarTareas" method="post">
        <label>Documento del colaborador:</label><br/>
        <input type="text" name="documentoColaborador" value="<%= documentoColaborador %>" /><br/><br/>

        <label>Nombre del colaborador:</label><br/>
        <input type="text" name="nombreColaborador" value="<%= nombreColaborador %>" /><br/><br/>

        <label>Número de habitaciones a asignar:</label><br/>
        <input type="number" name="cantidadHabitaciones" value="<%= cantidadHabitaciones %>" min="1" /><br/><br/>

        <label>Números de habitación (separados por comas):</label><br/>
        <textarea name="listaHabitaciones" rows="3" cols="40"><%= listaHabitaciones %></textarea><br/>
        <small>Ejemplo: 101, 102, 103</small><br/><br/>

        <input type="submit" value="Asignar tarea(s)" />
    </form>

    <p>
        <a href="bandeja">Ir a la bandeja de tareas</a> |
        <a href="home.jsp">Volver al inicio</a>
    </p>
</body>
</html>
