package com.biblioteca_untec.controller;

import com.biblioteca_untec.dao.LibroDAO;
import com.biblioteca_untec.model.Libro;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/libros")
public class LibroServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final LibroDAO libroDAO = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("usuarioLogueado") == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        List<Libro> libros = libroDAO.listarLibros();
        request.setAttribute("listaLibros", libros);
        request.getRequestDispatcher("libros.jsp").forward(request, response);
    }
}
