package com.biblioteca_untec.controller;

import com.biblioteca_untec.dao.PrestamoDAO;
import com.biblioteca_untec.model.Prestamo;
import java.io.IOException;
import java.sql.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/prestamos")
public class PrestamoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final PrestamoDAO prestamoDAO = new PrestamoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Prestamo> prestamos = prestamoDAO.listarPrestamos();
        request.setAttribute("listaPrestamos", prestamos);
        request.getRequestDispatcher("prestamos.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Prestamo prestamo = new Prestamo();
        prestamo.setUsuarioId(Integer.parseInt(request.getParameter("usuarioId")));
        prestamo.setLibroId(Integer.parseInt(request.getParameter("libroId")));
        prestamo.setFechaPrestamo(Date.valueOf(request.getParameter("fechaPrestamo")));
        prestamo.setFechaDevolucion(Date.valueOf(request.getParameter("fechaDevolucion")));
        prestamo.setEstado(request.getParameter("estado"));

        prestamoDAO.registrarPrestamo(prestamo);
        response.sendRedirect("prestamos");
    }
}
