<%@ page errorPage="error.jsp" %>
<!DOCTYPE html>
<html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="styles/home.css" rel="stylesheet">
        <title>FitLife Home Page</title>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.9.4/Chart.min.js"> </script>
    </head>

    <body>
        <div class="wrapper">
            <div class="sidebar">
                <h1>FITLIFE</h1>
                <ul>
                    <li><a href="/fitlife/home">Dashboard</a></li>
                    <li><a href="/fitlife/workouts">Workouts</a></li>
                    <li><a href="/fitlife/profile">Profile</a></li>
                    <li><a href="/fitlife/logout">Log Out</a></li>
                </ul>
            </div>

            <%
                Object username = session.getAttribute("username");
            %>
            <div class="main-content">
                <div class="header">
                    Welcome to FitLife, <%= session.getAttribute("username") %>. We are excited to have you here!
                </div>
                <div class="statistics">
                    <div class="statistic-one">Weekly Workouts Completed: x / 5</div>
                    <div class="statistic-two">Daily Calorie Intake: x / 2000</div>
                    <div class="statistic-three">Daily Water Intake: x / 8</div>
                </div>
                <div class="charts">
                    <div><canvas id="chart-one"></canvas></div>
                    <div><canvas id="chart-two"></canvas></div>
                </div>

                <div class="info">
                    <div>
                        place reserved for weka stuff
                    </div>
                </div>
            </div>
        </div>
        <script src="scripts/charts.js"></script>
    </body>
</html>
