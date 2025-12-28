<%@ page errorPage="error.jsp" language="java" contentType="text/html" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">

<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, initial-scale=1">
	<link href="styles/workouts.css" rel="stylesheet">
	<title>Edit Workout</title>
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
				<li><a href="/fitlife/logout"><i class="fas fa-arrow-right-from-bracket"></i>Log Out</a></li>
			</ul>
		</div>

		<div class="main-content">
			<div class="header">
                Edit Your Workout
			</div>

			<div class="info">
                <c:if test="${not empty workout}">
                    <form action="edit_workout" method="post" class="edit-workout-form">
                        <input type="hidden" name="workoutID" value="${workout.workoutID}" />

                        <label for="workoutName">Workout Name:</label>
                        <input type="text" id="workoutName" name="workoutName" value="${workout.workoutName}" required />

                        <label for="workoutType">Workout Type:</label>
                        <input type="text" id="workoutType" name="workoutType" value="${workout.workoutType}" required />

                        <label for="duration">Duration (minutes):</label>
                        <input type="number" id="duration" name="duration" value="${workout.duration}" required />

                        <label for="distance">Distance (km):</label>
                        <input type="number" step="0.01" name="distance" id="distance" value="${workout.distance}" />

                        <label for="calories">Calories:</label>
                        <input type="number" id="calories" name="calories" value="${workout.calories}" required />

                        <label for="workoutDate">Date and Time:</label>
                        <input type="datetime-local" id="workoutDate" name="workoutDate"
                               value="<fmt:formatDate value='${workout.workoutDate}' pattern='yyyy-MM-dd\'T\'HH:mm'/>" required />

                        <label for="notes">Notes:</label>
                        <textarea id="notes" name="notes">${workout.notes}</textarea>

                        <button type="submit" class="btn-save">Save Changes</button>
                        <a href="workouts" class="btn-cancel">Cancel</a>
                    </form>
                </c:if>

                <c:if test="${empty workout}">
                    <p>No workout found.</p>
                </c:if>
			</div>
		</div>
	</div>
</body>
</html>
