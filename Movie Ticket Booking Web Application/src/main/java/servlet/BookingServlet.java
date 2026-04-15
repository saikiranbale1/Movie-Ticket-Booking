package servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import dao.DBConnection;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/book")
public class BookingServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int userId = (int) req.getSession().getAttribute("user");
        int movieId = Integer.parseInt(req.getParameter("movieId"));
        int seats = Integer.parseInt(req.getParameter("seats"));
        double price = Double.parseDouble(req.getParameter("price"));

        double total = seats * price;

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO bookings(user_id,movie_id,seats,total_price) VALUES(?,?,?,?)"
            );

            ps.setInt(1, userId);
            ps.setInt(2, movieId);
            ps.setInt(3, seats);
            ps.setDouble(4, total);

            ps.executeUpdate();
            res.sendRedirect("success.jsp");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
