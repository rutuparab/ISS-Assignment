<html>
<head>
<title>Login</title>
<script>
function validate() {
    if(document.loginForm.username.value==""){
        alert("Username required"); return false;
    }
    if(document.loginForm.password.value==""){
        alert("Password required"); return false;
    }
}
</script>
</head>
<body>

<h2>Login</h2>

<form name="loginForm" action="login" method="post" onsubmit="return validate()">
Username: <input type="text" name="username"><br><br>
Password: <input type="password" name="password"><br><br>
<input type="submit" value="Login">
</form>

<a href="register.jsp">New User? Register</a>

</body>
</html>
