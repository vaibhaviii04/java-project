package booking;

import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        BookingModule bm = new BookingModule();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Booking System ===");

        for (int i = 0; i < 3; i++) {   // take 3 bookings (you can change this)

            System.out.print("\nEnter Room: ");
            String room = sc.nextLine();

            System.out.print("Enter Day: ");
            String day = sc.nextLine();

            System.out.print("Enter Start Time (HH:mm): ");
            String startStr = sc.nextLine();

            System.out.print("Enter End Time (HH:mm): ");
            String endStr = sc.nextLine();

            System.out.print("Enter Your Name: ");
            String user = sc.nextLine();

            // convert string to time
            LocalTime start = LocalTime.parse(startStr);
            LocalTime end = LocalTime.parse(endStr);

            TimeSlot slot = new TimeSlot(start, end);

            bm.requestBooking(room, day, slot, user);
        }

        bm.showAll();

        sc.close();
    }
}