<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>CleanSuite - Inicio de sesión</title>
</head>
<body>
    <h1>CleanSuite - Inicio de sesión</h1>

    <%
        String mensaje = (String) request.getAttribute("mensaje");
        String error = (String) request.getAttribute("error");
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

    <form action="login" method="post">
        <label>Documento (ID):</label>
        <input type="text" name="documento" /><br/><br/>

        <label>Contraseña:</label>
        <input type="password" name="password" /><br/><br/>

        <input type="submit" value="Iniciar sesión" />
    </form>

    <p>
        ¿No tiene usuario?
        <a href="registro">Registrarse</a>
    </p>
</body>
</html>
