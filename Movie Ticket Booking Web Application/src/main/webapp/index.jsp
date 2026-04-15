<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Movie Booking App</title>

<style>
    body {
        font-family: Arial;
        background-color: #f4f4f4;
        text-align: center;
        margin-top: 100px;
    }
    .container {
        background: white;
        padding: 30px;
        width: 400px;
        margin: auto;
        border-radius: 10px;
        box-shadow: 0px 0px 10px gray;
    }
    h1 {
        color: #333;
    }
    a {
        display: block;
        margin: 15px;
        padding: 10px;
        text-decoration: none;
        background: #007BFF;
        color: white;
        border-radius: 5px;
    }
    a:hover {
        background: #0056b3;
    }
</style>

</head>
<body>

<div class="container">
    <h1>🎬 Movie Ticket Booking</h1>
    
    <a href="jsp/login.jsp">Login</a>
    <a href="jsp/register.jsp">Register</a>
    <a href="jsp/movies.jsp">View Movies</a>
</div>

</body>
</html>