<%@ page errorPage="error.jsp" language="java" contentType="text/html" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="styles/profile.css" rel="stylesheet">
    <title>FitLife Profile Management</title>
    <script src="https://kit.fontawesome.com/b99e675b6e.js"></script>
</head>

<body>
    <div class="wrapper">
        <div class="sidebar">
            <h2>FitLife</h2>
            <ul>
                <li><a href="/fitlife/home"><i class="fas fa-home"></i>Dashboard</a></li>
                <li><a href="/fitlife/workouts"><i class="fas fa-user"></i>Workouts</a></li>
                <li><a href="/fitlife/profile"><i class="fas fa-user"></i>Profile</a></li>
                <li><a href="/fitlife/logout"><i class="fa fa-arrow-right-from-bracket"></i>Log Out</a></li>
            </ul>
        </div>

        <div class="main-content">
            <div class="header">
                FitLife Profile Management
            </div>

            <div class="info">

                <h2>Your Profile</h2>

                <form action="profile" method="post" class="profile-form">

                    <label>Username:</label>
                    <input type="text" name="username" value="${user.username}" required />

                    <label>Email:</label>
                    <input type="email" name="email" value="${user.email}" required />

                    <label>Change Password:</label>
                    <input type="password" name="password" placeholder="Enter new password (optional)" />

                    <button type="submit">Update Profile</button>

                </form>

                <c:if test="${not validated}">
                    <p class="message">Failed to set profile information</p>
                </c:if>
                <c:if test="${validated}">
                    <p class="message">Set new profile information</p>
                </c:if>
            </div>
        </div>
    </div>
</body>
</html>
