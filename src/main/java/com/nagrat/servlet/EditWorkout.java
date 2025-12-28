package com.nagrat.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.mariadb.jdbc.Connection;

import com.nagrat.dao.WorkoutDAO;
import com.nagrat.model.Workout;

@WebServlet("/edit_workout")
public class EditWorkout extends HttpServlet {
    WorkoutDAO workoutDAO;

    public EditWorkout() throws ClassNotFoundException, SQLException {
        this.workoutDAO = new WorkoutDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Workout w = new Workout();
            w.setWorkoutID(Integer.parseInt(request.getParameter("workoutID")));
            w.setWorkoutName(request.getParameter("workoutName"));
            w.setWorkoutName(request.getParameter("workoutType"));
            w.setDuration(Integer.parseInt(request.getParameter("duration")));
            w.setDistance(Integer.parseInt(request.getParameter("distance")));
            w.setCalories(Integer.parseInt(request.getParameter("calories")));
            w.setWorkoutDate(Timestamp.valueOf(request.getParameter("workoutDate")));
            w.setNotes(request.getParameter("notes"));

            workoutDAO.editWorkout(w);

            request.getRequestDispatcher("/workouts").forward(request, response);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int workoutID = Integer.valueOf(request.getParameter("id"));

        try {
            Workout w = workoutDAO.getWorkoutById(workoutID);
            request.setAttribute("workout", w);
            request.getRequestDispatcher("/edit_workout.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
        }


    }
}
