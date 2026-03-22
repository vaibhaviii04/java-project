package booking;

import java.time.LocalTime;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        BookingModule bm = new BookingModule();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to the Booking System ===");

        while (true) {

            System.out.println("\n1. Make a Booking");
            System.out.println("2. Show All Bookings");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            String choiceStr = sc.nextLine();

            if (choiceStr.equals("1")) {
                makeBooking(bm, sc);
            } else if (choiceStr.equals("2")) {
                bm.showAll();
            } else if (choiceStr.equals("3")) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("⚠ Invalid choice! Try again.");
            }
        }

        sc.close();
    }

    static void makeBooking(BookingModule bm, Scanner sc) {

        System.out.print("Enter Room: ");
        String room = sc.nextLine();

        System.out.print("Enter Day (e.g., Monday): ");
        String day = sc.nextLine();

        LocalTime start = null, end = null;
        while (true) {
            try {
                System.out.print("Enter Start Time (HH:mm): ");
                start = LocalTime.parse(sc.nextLine());

                System.out.print("Enter End Time (HH:mm): ");
                end = LocalTime.parse(sc.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("⚠ Invalid time format! Use HH:mm, try again.");
            }
        }

        System.out.print("Enter Your Name: ");
        String user = sc.nextLine();

        // Booking type
        String type = "";
        String date = "";
        while (true) {
            System.out.println("Booking Type:");
            System.out.println("1. One-Day Booking");
            System.out.println("2. Permanent Booking");
            System.out.print("Enter choice (1 or 2): ");
            String bChoice = sc.nextLine();

            if (bChoice.equals("1")) {
                type = "one";
                while (true) {
                    try {
                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        date = sc.nextLine();
                        LocalDate.parse(date);
                        break;
                    } catch (Exception e) {
                        System.out.println("⚠ Invalid date format! Use YYYY-MM-DD");
                    }
                }
                break;
            } else if (bChoice.equals("2")) {
                type = "permanent";
                break;
            } else {
                System.out.println("⚠ Invalid choice! Enter 1 or 2.");
            }
        }

        TimeSlot slot = new TimeSlot(start, end);

        bm.requestBooking(room, day, slot, user, type, date);
    }
}