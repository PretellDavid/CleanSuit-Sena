Proyecto de ejemplo CleanSuite para evidencia SENA
==================================================

Este proyecto contiene 3 módulos principales:

1. Inicio de sesión / Registro (Login, RegisterServlet, User, UserRepository)
2. Bandeja de tareas (BandejaTareasServlet, GestionTareaServlet, Task, TaskRepository)
3. Asignar tareas (AsignarTareasServlet, uso restringido a rol ADMIN)

Estructura principal:
- src/java/com/cleansuite/model      -> Clases de modelo
- src/java/com/cleansuite/controller -> Servlets
- web/                               -> Páginas JSP y WEB-INF/web.xml

Usuario ADMIN por defecto:
- Documento: 999999
- Contraseña: 999999

Pasos sugeridos:
- Importar como "Proyecto Web existente con código fuente" en NetBeans / Eclipse.
- Configurar un servidor (GlassFish, Payara, Tomcat) con soporte para servlets 3.x.
- Ejecutar el proyecto y probar:

  * http://localhost:8080/tu-contexto/login        (inicio de sesión)
  * http://localhost:8080/tu-contexto/registro     (registro)
  * Para bandeja y asignar tareas se navega desde home.jsp después del login.

Recuerde:
- Actualizar el archivo enlace_repositorio.txt con el enlace real a su repositorio Git.
- Comprimir la carpeta con el nombre NOMBREAPELLIDO_AA2_EV02.zip para enviar al SENA.
