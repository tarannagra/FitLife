package com.nagrat.dao;

import java.sql.*;

import com.nagrat.dao.DatabaseConfiguration;
import com.nagrat.model.Workout;

public class WorkoutDAO extends DatabaseConfiguration {
    public final Connection connection;

    public WorkoutDAO() throws SQLException, ClassNotFoundException {
        Class.forName("org.mariadb.jdbc.Driver");
        this.connection = DriverManager.getConnection(url);
    }

    public String idToWorkouts(int userID) throws SQLException {
        String sql = "SELECT u.userID, w.workoutName FROM workouts w JOIN users u ON w.userID = %1$d";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(sql, userID))) {
            rs.next();
            return rs.getString("workoutName");
        }
    }

    private boolean validate(int userID, String workoutName) throws SQLException {
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(
                        "SELECT u.userID, w.workoutName FROM workouts w JOIN users u ON w.userID = u.userID"))) {
            return rs.next();
        }
    }

    public Workout getWorkoutById(int id) throws SQLException {
        String sql = "SELECT * FROM workouts WHERE workoutID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Workout w = new Workout();
                    w.setWorkoutID(rs.getInt("workoutID"));
                    w.setWorkoutName(rs.getString("workoutName"));
                    w.setWorkoutType(rs.getString("workoutType"));
                    w.setDuration(rs.getInt("duration"));
                    w.setDistance(rs.getInt("duration"));
                    w.setCalories(rs.getInt("calories"));
                    w.setWorkoutDate(rs.getTimestamp("workoutDate"));
                    w.setNotes(rs.getString("notes"));
                    return w;
                } else {
                    return null; // no workout found with that ID
                }
            }
        }
    }

    // w/out notes
    public boolean addWorkout(int userID, String workoutName, String workoutType, String duration, String calories,
            String workoutDate) throws SQLException {
        String values = "VALUES (%1$d, '%2$s', '%3$s', '%4$s', '%5$s', '%6$s')";
        String addQuery = "INSERT INTO workouts (userID, workoutName, workoutType, duration, calories, workoutDate) "
                + String.format(values, userID, workoutName, workoutType, duration, calories, workoutDate);

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(addQuery)) {
            return validate(userID, workoutName);
        }
    }

    // w/ notes
    public boolean addWorkout(int userID, String workoutName, String workoutType, String duration, String calories,
            String workoutDate, String notes) throws SQLException {
        String values = "VALUES (%1$d, '%2$s', '%3$s', '%4$s', '%5$s', '%6$s', '%7$s')";
        String addQuery = "INSERT INTO workouts (userID, workoutName, workoutType, duration, calories, workoutDate, notes) "
                + String.format(values, userID, workoutName, workoutType, duration, calories, workoutDate, notes);

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(addQuery)) {
            return validate(userID, workoutName);
        }
    }

    public boolean editWorkout(Workout w) throws SQLException {
        String sql = "UPDATE workouts SET workoutName=?, workoutType=?, duration=?, distance=?, calories=?, workoutDate=?, notes=? WHERE workoutID=?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, w.getWorkoutName());
            ps.setString(2, w.getWorkoutType());
            ps.setDouble(3, w.getDuration());
            ps.setDouble(4, w.getDistance());
            ps.setInt(5, w.getCalories());
            ps.setTimestamp(6, w.getWorkoutDate());
            ps.setString(7, w.getNotes());
            ps.setInt(8, w.getWorkoutID());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteWorkout(int workoutID) throws SQLException {
        String sql = "DELETE FROM workouts WHERE workoutID = %1$d";
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(sql, workoutID))) {
            return !rs.next(); // if not rs.next() then true => false and false => true
        }
    }
}
