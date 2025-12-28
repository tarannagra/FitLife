package com.nagrat.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// created as a standalone file which can be used to have
// the required database configuration files, such as the url
import com.nagrat.dao.DatabaseConfiguration;
import com.nagrat.model.User;

public class UserDAO extends DatabaseConfiguration {
    // private final String url =
    // "jdbc:mariadb://localhost:3306/fitlife?user=fitlife&password=fitlifeAdm!n";
    public final Connection connection;

    public UserDAO() throws SQLException, ClassNotFoundException {
        // To avoid the constant re-connections to the database
        Class.forName("org.mariadb.jdbc.Driver");
        this.connection = DriverManager.getConnection(url);
    }

    // Validate
    private boolean validate(String column, String attr) throws SQLException {
        String sql = "SELECT username from users WHERE %1$s = '%2$s'";
        System.out.println(String.format(sql, column, attr));
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(sql, column, attr))) {
            return rs.next(); // since return boolean anyways
        }
    }

    // Validate
    private boolean validate(String username, String email, String password) throws SQLException {
        String valSQL = "SELECT username, email, password FROM users WHERE username = '%1$s' AND email = '%2$s' AND password = '%3$s'";
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(valSQL, username, email, password))) {
            return rs.next();
        }
    }

    public int usernameToID(String username) throws SQLException {
        String sql = "SELECT userID FROM users WHERE username = '%1$s'";
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(sql, username))) {
            if (rs.next())
                return rs.getInt(1);
            else
                return 0;
        }
    }

    public int emailToID(String email) throws SQLException {
        String sql = "SELECT userID FROM users WHERE email = '%1$s'";
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(sql, email))) {
            // cool way to do a concise if statement
            if (rs.next())
                return rs.getInt(1);
            else
                return 0;
        }
    }

    public String idToUsername(int userID) throws SQLException {
        String sql = "SELECT username FROM users WHERE userID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userID);
            ResultSet rs = ps.executeQuery();
            if (rs.next())
                return rs.getString(1);
            else
                return "null";
        }
    }

    public User getUserById(int userID) {
        String sql = "SELECT userID, username, email, password FROM users WHERE userID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setUserID(rs.getInt("userID"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int register(String username, String email, String password) throws SQLException {
        String registerSQL = "INSERT INTO users (username, email, password) VALUES ('%1$s', '%2$s', '%3$s')"; // 3
                                                                                                              // format
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(registerSQL, username, email, password))) {
            if (validate(username, email, password)) {
                return 1;
            } else {
                return 0;
            }
        }
    }

    public void manageProfile(int userID, String username, String email, String password) throws SQLException {
        String sql = "UPDATE users SET username = ?, email = ?, password = ? WHERE userID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setInt(4, userID);
            ps.executeUpdate();
        }
    }

    public boolean delete(int userId) throws SQLException {
        // String usernameToBeGone = idToUsername(userId); // match userId -> username
        String danger = "DELETE FROM users WHERE userID = %1$d";
        Statement st = connection.createStatement();
        st.executeQuery(String.format(danger, userId));
        System.out.println("Validating... (FALSE if gone, TRUE if still there)");
        return validate("username", "janedoe");
    }

    public boolean login(String email, String password) throws SQLException {
        // maybe change func name?
        String sql = "SELECT userID FROM users WHERE email = '%1$s' AND password = '%2$s'";
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(String.format(sql, email, password))) {
            return rs.next();
        }
    }
}
