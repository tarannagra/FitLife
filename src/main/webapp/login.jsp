<%@ page errorPage="error.jsp" %>
<!doctype html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>FitLife Login</title>
        <link href="styles/login.css" rel="stylesheet">
    </head>

    <body>
        <h1>Login to FitLife</h1>
        <div class="loginform">
            <form action="login" method="post">
                <label>Enter Email:</label>
                <input type="email" name="email">
                <label>Enter Password:</label>
                <input type="password" name="password">
                <button>Login</button>
                <h2>Don't have an account. Register <a href="/fitlife/register">here.</a></h2>
            </form>
        </div>
    </body>

</html>
