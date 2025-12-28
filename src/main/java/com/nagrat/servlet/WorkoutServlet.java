package com.nagrat.servlet;

import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.mariadb.jdbc.Connection;

import com.nagrat.dao.WorkoutDAO;
import com.nagrat.model.Workout;

@WebServlet("/workouts")
public class WorkoutServlet extends HttpServlet {
	WorkoutDAO workoutDAO;

	public WorkoutServlet() throws ClassNotFoundException, SQLException {
		this.workoutDAO = new WorkoutDAO();
	}

	public void init() throws ServletException {
		try {
			Class.forName("org.mariadb.jdbc.Driver");
			ServletContext context = getServletContext();
			context.setAttribute("databaseConnection", workoutDAO.connection);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		Object validated = session.getAttribute("validated");
		if (session == null || validated == null) {
			response.sendRedirect("login");
			return;
		}

		Integer userID = (Integer) session.getAttribute("userID");
		List<Workout> workouts = new ArrayList<>();
		Connection con = (Connection) getServletContext().getAttribute("databaseConnection");

		String sql = "SELECT workoutID, workoutName, workoutType, duration, distance, calories, workoutDate, notes FROM workouts WHERE userID = ?";
		try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, userID);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Workout w = new Workout();
				w.setWorkoutID(rs.getInt("workoutID"));
				w.setWorkoutName(rs.getString("workoutName"));
				w.setWorkoutType(rs.getString("workoutType"));
				w.setDuration(rs.getDouble("duration"));
				w.setDistance(rs.getDouble("distance"));
				w.setCalories(rs.getInt("calories"));
				w.setWorkoutDate(rs.getTimestamp("workoutDate"));
				w.setNotes(rs.getString("notes"));
				workouts.add(w);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("error", "DB Err");
		}

		request.setAttribute("workouts", workouts);
		request.getRequestDispatcher("/workouts.jsp").forward(request, response);
	}

}
