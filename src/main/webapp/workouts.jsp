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
	<title>FitLife Workouts Page</title>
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
				<c:choose>
					<c:when test="${not empty workouts}">
						Find your workouts here:
					</c:when>
					<c:otherwise>
						To get started, add your workouts now!
					</c:otherwise>
				</c:choose>
			</div>
			<div class="info">
                <c:choose>
                    <c:when test="${removed}">
                        Workout successfully deleted!
                    </c:when>
					<c:otherwise>
                        
					</c:otherwise>
                </c:choose>
				<div>
					<table border="1">
						<thead>
							<tr>
								<th>Workout Name</th>
								<th>Workout Type</th>
								<th>Duration (mins)</th>
								<th>Distance (km)</th>
								<th>Calories</th>
								<th>Workout Date</th>
								<th>Notes</th>
								<th>Action</th>
							</tr>
						</thead>
						<tbody>
							<c:choose>
								<c:when test="${not empty workouts}">
									<c:forEach var="w" items="${workouts}">
										<tr>
											<td>${w.workoutName}</td>
											<td>${w.workoutType}</td>
											<td>${w.duration}</td>
											<td>${w.distance}</td>
											<td>${w.calories}</td>
											<td>
												<fmt:formatDate value="${w.workoutDate}" pattern="dd/MM/yyyy HH:mm"/>
											</td>
											<td>
												<c:choose>
													<c:when test="${not empty w.notes}">
														${w.notes}
													</c:when>
													<c:otherwise>
														N/A
													</c:otherwise>
												</c:choose>
											</td>
											<td>
												<a href="edit_workout?id=${w.workoutID}" class="btn btn-edit">Edit</a>
												<a href="delete_workout?id=${w.workoutID}" class="btn btn-delete" onclick="return confirm('Are you sure you want to delete this workout?');">Delete</a>
											</td>
										</tr>
									</c:forEach>
								</c:when>
								<c:otherwise>
									<tr><td colspan="6">No workouts found.</td></tr>
								</c:otherwise>
							</c:choose>
						</tbody>
					</table>
				</div>
			</div>

		</div>
	</div>
</body>
</html>
