<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ page import="com.cleansuite.model.Task" %>
<!DOCTYPE html>
<html>
<head>
    <title>CleanSuite - Gestión de tarea</title>
</head>
<body>
    <%
        Task tarea = (Task) request.getAttribute("tarea");
        String error = (String) request.getAttribute("error");
        String mensaje = (String) request.getAttribute("mensaje");

        if (tarea == null) {
    %>
        <p>No se encontró la tarea a gestionar.</p>
        <p><a href="bandeja">Volver a la bandeja</a></p>
    </body>
</html>
    <%
        return;
        }
    %>

    <h1>Gestión de tarea</h1>

    <p><strong>ID:</strong> <%= tarea.getId() %></p>
    <p><strong>Responsable:</strong> <%= tarea.getResponsableNombre() %> (<%= tarea.getResponsableDocumento() %>)</p>
    <p><strong>Habitación:</strong> <%= tarea.getNumeroHabitacion() %></p>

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

    <form action="gestionTarea" method="post">
        <input type="hidden" name="id" value="<%= tarea.getId() %>" />

        <h3>Check list</h3>
        <label>
            <input type="checkbox" name="checkOut"
                   <%= tarea.isCheckOut() ? "checked" : "" %> />
            Check out
        </label><br/>

        <label>
            <input type="checkbox" name="servicio"
                   <%= tarea.isServicio() ? "checked" : "" %> />
            Servicio
        </label><br/>

        <label>
            <input type="checkbox" name="servicioCompleto"
                   <%= tarea.isServicioCompleto() ? "checked" : "" %> />
            Servicio completo
        </label><br/><br/>

        <h3>Estado de la tarea</h3>
        <select name="estado">
            <option value="">-- Seleccione --</option>
            <option value="PENDIENTE" <%= "PENDIENTE".equals(tarea.getEstado()) ? "selected" : "" %>>Pendiente</option>
            <option value="EN_CURSO" <%= "EN_CURSO".equals(tarea.getEstado()) ? "selected" : "" %>>En curso</option>
            <option value="FINALIZADO" <%= "FINALIZADO".equals(tarea.getEstado()) ? "selected" : "" %>>Finalizado</option>
            <option value="NO_MOLESTAR" <%= "NO_MOLESTAR".equals(tarea.getEstado()) ? "selected" : "" %>>No molestar</option>
            <option value="NO_REQUIERE_SERVICIO" <%= "NO_REQUIERE_SERVICIO".equals(tarea.getEstado()) ? "selected" : "" %>>Servicio no requerido</option>
        </select>
        <br/><br/>

        <h3>Observaciones</h3>
        <textarea name="observaciones" rows="4" cols="50"><%= tarea.getObservaciones() %></textarea>
        <br/><br/>

        <input type="submit" value="Guardar tarea" />
    </form>

    <p>
        <a href="bandeja">Volver a la bandeja</a>
    </p>
</body>
</html>
