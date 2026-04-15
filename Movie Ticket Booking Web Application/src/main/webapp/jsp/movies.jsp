<%@ page import="java.util.*,model.Movie" %>
<!DOCTYPE html>
<html>
<head>
<title>Movies</title>
</head>
<body>

<h2>Available Movies</h2>

<table border="1">
<tr>
    <th>Title</th>
    <th>Genre</th>
    <th>Show Time</th>
    <th>Price</th>
</tr>

<%
List<Movie> list = (List<Movie>) request.getAttribute("movies");

if(list != null){
    for(Movie m : list){
%>
<tr>
    <td><%= m.getTitle() %></td>
    <td><%= m.getGenre() %></td>
    <td><%= m.getShowTime() %></td>
    <td><%= m.getPrice() %></td>
</tr>
<%
    }
}
%>

</table>

</body>
</html>