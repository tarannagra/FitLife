<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="styles/home.css" rel="stylesheet">
        <title>Error!</title>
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

            <div class="main-content">
                <div class="header">
                    An error has occured. Details below:
                </div>

                <div class="info">
                    <div>
                        Details: <%= exception.getMessage() %>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
