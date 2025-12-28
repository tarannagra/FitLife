package com.nagrat.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.nagrat.dao.UserDAO;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private UserDAO userDAO;

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        HttpSession session = request.getSession(false);
        Object validated = session.getAttribute("validated");
        if (session == null || validated == null) {
            response.sendRedirect("login");
            return;
        }
        request.getRequestDispatcher("/home.jsp").forward(request, response);
    }
}
