package controller;

import model.*;

public class TaxiBooking {
    Taxi[] myTaxis;

    public TaxiBooking() {
        myTaxis = new Taxi[4];
        for (int i = 0; i < 4; i++) {
            myTaxis[i] = new Taxi(i);
        }
    }

    int calculateAmount(char pickup, char drop){
        int dist = Math.abs(drop - pickup)* 15;
        if(dist<=5){
            return 100;
        }
        return 100 + (dist-5)*10;
    }

    public void booking(int custID, char pickup, char drop, int pickupTime) {
        // allocate taxi 
        Taxi allocatedTaxi = null;
        int minDist = Integer.MAX_VALUE;
        for(Taxi t : myTaxis){
            int dist = Math.abs(t.getCurrPos() - pickup);
            if(dist< minDist){
                minDist = dist;
                allocatedTaxi = t;
            }else if(dist==minDist){
                allocatedTaxi = t.getEarnings() < allocatedTaxi.getEarnings() ?
                                t : allocatedTaxi;
            }
        }

        int dropTime = pickupTime + Math.abs(pickup - drop);
        int amount = calculateAmount(pickup,drop);
        Bookings newone = new Bookings(custID, pickup, drop, pickupTime, dropTime, amount);
        System.out.println(newone);
        allocatedTaxi.setBookingList(newone);
    }

}
