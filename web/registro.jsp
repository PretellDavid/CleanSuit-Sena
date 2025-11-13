<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>CleanSuite - Registro</title>
</head>
<body>
    <h1>Registro de usuario - CleanSuite</h1>

    <%
        String error = (String) request.getAttribute("error");
        if (error != null) {
    %>
        <p style="color:red;"><%= error %></p>
    <%
        }
    %>

    <form action="registro" method="post">
        <label>Nombre completo:</label>
        <input type="text" name="nombreCompleto" /><br/><br/>

        <label>Documento de identidad:</label>
        <input type="text" name="documento" /><br/><br/>

        <label>Contraseña (igual al documento):</label>
        <input type="password" name="password" /><br/><br/>

        <input type="submit" value="Registrar" />
    </form>

    <p>
        ¿Ya tiene usuario?
        <a href="login">Iniciar sesión</a>
    </p>
</body>
</html>
