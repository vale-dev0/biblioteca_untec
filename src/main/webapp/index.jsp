<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Biblioteca Digital UNTEC - Login</title>
    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
        rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
        crossorigin="anonymous"
    >
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles/styles.css">
</head>
<body>
    <div class="contenedor">
        <h1>Biblioteca Digital UNTEC</h1>
        <p>Inicia sesión para consultar libros y préstamos.</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="mensaje-error">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <form action="login" method="post">
            <label for="correo">Correo</label>
            <input type="email" id="correo" name="correo" placeholder="correo@untec.edu" required>

            <label for="clave">Clave</label>
            <input type="password" id="clave" name="clave" placeholder="Ingrese su clave" required>

            <button type="submit">Ingresar</button>
        </form>
    </div>
</body>
</html>
