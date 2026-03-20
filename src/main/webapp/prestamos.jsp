<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %> <%@
taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Gestión de Préstamos</title>
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous"
    />
    <link rel="stylesheet" href="<%= request.getContextPath() %>/styles/styles.css" />
  </head>
  <body>
    <div class="acciones">
      <a href="libros">Ver libros</a>
      <a href="index.jsp">Volver al login</a>
    </div>

    <div class="seccion">
      <h1>Registrar Préstamo</h1>
      <form action="prestamos" method="post">
        <label for="usuarioId">ID del usuario</label>
        <input type="number" id="usuarioId" name="usuarioId" required />

        <label for="libroId">ID del libro</label>
        <input type="number" id="libroId" name="libroId" required />

        <label for="fechaPrestamo">Fecha de préstamo</label>
        <input type="date" id="fechaPrestamo" name="fechaPrestamo" required />

        <label for="fechaDevolucion">Fecha de devolución</label>
        <input
          type="date"
          id="fechaDevolucion"
          name="fechaDevolucion"
          required
        />

        <label for="estado">Estado</label>
        <input
          type="text"
          id="estado"
          name="estado"
          placeholder="Ejemplo: ACTIVO"
          required
        />

        <button type="submit">Guardar préstamo</button>
      </form>
    </div>

    <div class="seccion">
      <h2>Listado de Préstamos</h2>

      <c:if test="${empty listaPrestamos}">
        <div class="mensaje-vacio">
          No hay préstamos registrados en este momento.
        </div>
      </c:if>

      <c:if test="${not empty listaPrestamos}">
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>ID Usuario</th>
              <th>ID Libro</th>
              <th>Fecha Préstamo</th>
              <th>Fecha Devolución</th>
              <th>Estado</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach var="prestamo" items="${listaPrestamos}">
              <tr>
                <td><c:out value="${prestamo.id}" /></td>
                <td><c:out value="${prestamo.usuarioId}" /></td>
                <td><c:out value="${prestamo.libroId}" /></td>
                <td><c:out value="${prestamo.fechaPrestamo}" /></td>
                <td><c:out value="${prestamo.fechaDevolucion}" /></td>
                <td><c:out value="${prestamo.estado}" /></td>
              </tr>
            </c:forEach>
          </tbody>
        </table>
      </c:if>
    </div>
  </body>
</html>
