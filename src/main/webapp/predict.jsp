<%@ page errorPage="error.jsp" language="java" contentType="text/html" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="styles/home.css" rel="stylesheet">
        <title>FitLife Home Page</title>
        <script src="https://kit.fontawesome.com/b99e675b6e.js"></script>
    </head>

    <body>
        <div class="wrapper">
            <div class="sidebar">
                <h2>FitLife</h2>
                <ul>
                    <li><a href="/fitlife/home"><i class="fas fa-home"></i>Dashboard</a></li>
                    <li><a href="/fitlife/workouts"><i class="fas fa-user"></i>Workouts</a></li>
                    <li><a href="/fitlife/profile"><i class="fas fa-home"></i>Profile</a></li>
                    <li><a href="/fitlife/logout"><i class="fas fa-home"></i>Log Out</a></li>
                </ul>
            </div>

            <%
                Object username = session.getAttribute("username");
            %>
            <div class="main-content">
                <div class="header">
                    Welcome to FitLife, <%= session.getAttribute("username") %>. We are excited to have you here!
                </div>

                <div class="info">
                    <div>
                        <form action="predict" method="post">
                            <label>Duration (mins):</label>
                            <input type="number" name="duration" required><br>

                            <label>Distance (km):</label>
                            <input type="number" step="0.01" name="distance" required><br>

                            <label>Calories:</label>
                            <input type="number" name="calories" required><br>

                            <label>Notes:</label>
                            <input type="text" name="notes"><br>

                            <button type="submit">Predict Activity</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
