package model;

public class Bookings {
    static int count = 0;
    private int bookingID;
    private int custID;
    private char from;
    private char to;
    private int pickupTime;
    private int dropTime;
    private int amount;
    public Bookings(int custID, char from, char to, int pickupTime, int dropTime, int amount) {
        this.bookingID = ++count;
        this.custID = custID;
        this.from = from;
        this.to = to;
        this.pickupTime = pickupTime;
        this.dropTime = dropTime;
        this.amount = amount;
    }
    public int getBookingID() {
        return bookingID;
    }
    public int getCustID() {
        return custID;
    }
    public char getFrom() {
        return from;
    }
    public char getTo() {
        return to;
    }
    public int getPickupTime() {
        return pickupTime;
    }
    public int getDropTime() {
        return dropTime;
    }
    public int getAmount() {
        return amount;
    }
    @Override
    public String toString() {
        return "Bookings [bookingID=" + bookingID + ", custID=" + custID + ", from=" + from + ", to=" + to
                + ", pickupTime=" + pickupTime + ", dropTime=" + dropTime + ", amount=" + amount + "]";
    }

    
}
