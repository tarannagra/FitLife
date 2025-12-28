package com.nagrat.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.nagrat.dao.UserDAO;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    UserDAO userDAO;

    public RegisterServlet() throws SQLException, ClassNotFoundException {
        this.userDAO = new UserDAO();
    }

    // protected void init(HttpServletRequest request, HttpServletResponse response)
    // throws SQLException, ClassNotFoundException {
    // this.databaseAccess = new DatabaseAccess(); // must do for each where
    // database is used
    // }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            // 0 => failed => goes to default
            // 1 => success
            // 2 => email is pre-existing
            // maybe add one for username too, 3?

            // switch instead of if else for a more concise method?
            switch (userDAO.register(username, email, password)) {
                case 1:
                    response.sendRedirect("login");
                    break;
                case 2:
                    response.sendRedirect("404");
                    break;
                default:
                    response.sendRedirect("404");
                    break;
            }
        } catch (SQLException exception) {
            response.setStatus(500);
            request.getRequestDispatcher("/404.jsp").forward(request, response);
            return;
        }
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // implement register from:
        // databaseAccess.register();

        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }
}
