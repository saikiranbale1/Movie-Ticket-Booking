package model;

public class Booking {

    private int id;
    private int userId;
    private int movieId;
    private int seats;
    private double totalPrice;

    // Default Constructor
    public Booking() {}

    // Parameterized Constructor
    public Booking(int id, int userId, int movieId, int seats, double totalPrice) {
        this.id = id;
        this.userId = userId;
        this.movieId = movieId;
        this.seats = seats;
        this.totalPrice = totalPrice;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}