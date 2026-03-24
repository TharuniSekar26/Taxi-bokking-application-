package View;

import java.util.*;

import controller.TaxiBooking;

public class TaxiView {
    static void start() {
        TaxiBooking tb = new TaxiBooking();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for booking\n Enter 2 for display details\n enter 3 for exit");
        while (true) {
            int ch = sc.nextInt();
            if (ch == 1) {
                // cust id, pickup, drop, time
                int custID = sc.nextInt();
                char pickup = sc.next().charAt(0);
                char drop = sc.next().charAt(0);
                int time = sc.nextInt();

                tb.booking(custID, pickup, drop, time);
            } else if (ch == 2) {

            } else {
                break;
            }
        }

    }

    public static void main(String[] args) {
        start();
    }
}
