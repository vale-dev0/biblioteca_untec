<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Libros Disponibles</title>
    <link
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
        rel="stylesheet"
        integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
        crossorigin="anonymous"
    >
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles/styles.css">
</head>
<body>
    <div class="encabezado">
        <h1>Catálogo de Libros</h1>
        <p>
            Bienvenido,
            <c:out value="${sessionScope.usuarioLogueado.nombre}" default="Usuario" />.
        </p>
        <div class="acciones">
            <a href="prestamos">Ver préstamos</a>
            <a href="index.jsp">Volver al login</a>
        </div>
    </div>

    <c:if test="${empty listaLibros}">
        <div class="mensaje-vacio">
            No hay libros registrados en este momento.
        </div>
    </c:if>

    <c:if test="${not empty listaLibros}">
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Título</th>
                    <th>Autor</th>
                    <th>Categoría</th>
                    <th>Estado</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="libro" items="${listaLibros}">
                    <tr>
                        <td><c:out value="${libro.id}" /></td>
                        <td><c:out value="${libro.titulo}" /></td>
                        <td><c:out value="${libro.autor}" /></td>
                        <td><c:out value="${libro.categoria}" /></td>
                        <td>
                            <c:if test="${libro.disponible}">
                                <span class="disponible">Disponible</span>
                            </c:if>
                            <c:if test="${not libro.disponible}">
                                <span class="no-disponible">Prestado</span>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</body>
</html>
