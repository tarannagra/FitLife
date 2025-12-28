package com.nagrat.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// Local Helper
import com.nagrat.dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    UserDAO userDAO;

    public LoginServlet() throws SQLException, ClassNotFoundException {
        this.userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            if (userDAO.login(email, password)) {
                HttpSession session = request.getSession(true);
                int userID = userDAO.emailToID(email);
                session.setAttribute("validated", true);
                session.setAttribute("userEmail", email);
                session.setAttribute("cGFzc3dvcmQ", password);
                session.setAttribute("userID", userID);
                session.setAttribute("username", userDAO.idToUsername(userID));

                request.getRequestDispatcher("/home.jsp").forward(request, response);
            } else {
                request.setAttribute("validated", false);
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } catch (SQLException sqlException) {
            response.setStatus(500);
            request.getRequestDispatcher("/404.jsp").forward(request, response);
            return;
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    // private void destory(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
    //     // simulate closing of the database, or alternatively make a call to close the database connection
    //     // actually, yes, close the database connection from this. make a func in DatabaseAccess.java and see what can be done here
    // }
}
