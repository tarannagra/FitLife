package com.nagrat.servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.mariadb.jdbc.Connection;

import com.nagrat.dao.WorkoutDAO;
import com.nagrat.model.Workout;

@WebServlet("/delete_workout")
public class DeleteWorkout extends HttpServlet {
	WorkoutDAO workoutDAO;

	public DeleteWorkout() throws ClassNotFoundException, SQLException {
		this.workoutDAO = new WorkoutDAO();
	}

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String workoutID = request.getParameter("id");
        try {
            boolean deleted = workoutDAO.deleteWorkout(Integer.parseInt(workoutID)); 
            if (deleted) {
                request.setAttribute("removed", true);
            } else {
                request.setAttribute("removed", false);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        request.getRequestDispatcher("/workouts.jsp").forward(request, response);
	}
}
