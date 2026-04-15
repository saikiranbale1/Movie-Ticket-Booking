package dao;

import java.sql.*;
import model.Booking;

public class BookingDAO {

    public boolean bookTicket(Booking booking) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO bookings(user_id, movie_id, seats, total_price) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, booking.getUserId());
            ps.setInt(2, booking.getMovieId());
            ps.setInt(3, booking.getSeats());
            ps.setDouble(4, booking.getTotalPrice());

            int rows = ps.executeUpdate();
            if (rows > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}