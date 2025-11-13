<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="com.cleansuite.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <title>CleanSuite - Inicio</title>
</head>
<body>
    <%
        User u = (User) session.getAttribute("usuarioLogueado");
        String error = (String) request.getAttribute("error");

        if (u == null) {
    %>
        <p>No hay sesión activa. <a href="login">Ir al login</a></p>
    </body>
</html>
    <%
        return;
        }
    %>

    <h1>Bienvenido(a), <%= u.getNombreCompleto() %></h1>
    <p>Documento: <%= u.getDocumento() %></p>
    <p>Rol: <%= u.getRol() %></p>

    <%
        if (error != null) {
    %>
        <p style="color:red;"><%= error %></p>
    <%
        }
    %>

    <h3>Opciones</h3>
    <ul>
        <li><a href="bandeja">Ir a bandeja de tareas</a></li>
        <%
            if ("ADMIN".equalsIgnoreCase(u.getRol())) {
        %>
        <li><a href="asignarTareas">Asignar tareas</a></li>
        <%
            }
        %>
    </ul>

    <p><a href="login">Cerrar sesión (simulada volviendo al login)</a></p>
</body>
</html>
