package model;

import java.util.*;

public class Taxi {
    private int taxiId;
    private int earnings;
    private int freeAt;
    private char currPos;
    private List<Bookings> l = new ArrayList<>();
    // constuctor
    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        earnings = 0;
        freeAt = 0;
        currPos = 'A';
    }
    public int getTaxiId() {
        return taxiId;
    }
    public int getEarnings() {
        return earnings;
    }
    public int getFreeAt() {
        return freeAt;
    }
    public char getCurrPos() {
        return currPos;
    }
    public List<Bookings> getL() {
        return l;
    }

    public void setBookingList(Bookings newone){
        l.add(newone);
        freeAt = newone.getDropTime();
        earnings += newone.getAmount();
        currPos = newone.getTo();
    }
   
    
}