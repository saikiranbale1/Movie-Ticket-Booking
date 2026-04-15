<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<style>
body { font-family: Arial; text-align:center; margin-top:100px; }
form { display:inline-block; padding:20px; border:1px solid #ccc; }
input { margin:10px; padding:8px; width:200px; }
button { padding:8px 15px; }
</style>
</head>
<body>

<h2>Login</h2>

<form action="../login" method="post">
    <input type="email" name="email" placeholder="Enter Email" required><br>
    <input type="password" name="password" placeholder="Enter Password" required><br>
    <button type="submit">Login</button>
</form>

<br>
<a href="register.jsp">New User? Register Here</a>

</body>
</html>