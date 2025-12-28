<%@ page errorPage="error.jsp" %>
<!DOCTYPE html>
<html lang="en">

<head>
    <link rel="stylesheet" href="styles/register.css">
    <title>FitLife Register</title>
</head>

<body>
    <h1>Register to FitLife</h1>
        <div class="registerform">
            <form action="register" method="post">
                <label>Enter Username</label>
                <input type="username" name="username" required>
                <label>Enter Email</label>
                <input type="email" name="email" required>
                <label>Enter Password</label>
                <input type="password" name="password" required>
                <label>Re-Enter Password</label>
                <input type="password" name="password" required>
                <button>Register</button>
                <h2>Have an account. Login <a href="/fitlife/login">here.</a></h2>
            </form>
        <span class="error">
            <%= request.getAttribute("error")==null ? "" : request.getAttribute("error") %>
        </span>
        </div>
</body>

</html>
