package com.nagrat.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.nagrat.dao.UserDAO;
import com.nagrat.model.User;

@WebServlet("/profile")
public class ProfileManagementServlet extends HttpServlet {
	private UserDAO userDAO;

	public ProfileManagementServlet() throws SQLException, ClassNotFoundException {
		this.userDAO = new UserDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		Object validated = session.getAttribute("validated");
		if (validated == null) {
			response.sendRedirect("login");
			return;
		}
		Integer userId = (Integer) session.getAttribute("userID");
		if (userId == null) {
			response.sendRedirect("login");
			return;
		}
		User user = userDAO.getUserById(userId);
		request.setAttribute("user", user);
		request.getRequestDispatcher("/profile.jsp").forward(request, response);
	}


	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Integer userId = (Integer) session.getAttribute("userID");

		if (userId == null) {
			response.sendRedirect("login");
			return;
		}

		String newUsername = request.getParameter("username");
		String newEmail = request.getParameter("email");
		String newPassword = request.getParameter("password");
		if (newPassword.length() == 0 || newPassword == null) {
			// set old pw -> new pw
			newPassword = (String) session.getAttribute("cGFzc3dvcmQ");
		}

		try {
			userDAO.manageProfile(userId, newUsername, newEmail, newPassword);
			request.setAttribute("validated", true);
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("validated", false);
			request.setAttribute("error", "Failed to update profile.");
		}
		request.getRequestDispatcher("/profile.jsp").forward(request, response);
		// response.sendRedirect("profile");
	}
}
