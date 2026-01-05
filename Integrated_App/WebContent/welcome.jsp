<%@ page session="true" %>
<html>
<body>

<h2>Welcome ${sessionScope.user}</h2>

<form action="logout" method="post">
<input type="submit" value="Logout">
</form>

</body>
</html>
