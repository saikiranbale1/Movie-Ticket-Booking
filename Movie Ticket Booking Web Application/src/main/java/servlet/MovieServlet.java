package servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import dao.MovieDAO;
import model.Movie;

@WebServlet("/movies")
public class MovieServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Create DAO object
        MovieDAO dao = new MovieDAO();

        // Fetch movie list
        List<Movie> movieList = dao.getAllMovies();

        // Set data to request
        request.setAttribute("movies", movieList);

        // Forward to JSP page
        RequestDispatcher rd = request.getRequestDispatcher("jsp/movies.jsp");
        rd.forward(request, response);
    }
}