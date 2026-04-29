package module;

import model.Classroom;
import java.util.HashMap;
import java.util.ArrayList;

public class Booking {

    HashMap<String, Classroom> rooms;
    ArrayList<String> bookings = new ArrayList<>();

    public Booking(HashMap<String, Classroom> rooms) {
        this.rooms = rooms;
    }

    public void requestBooking(String room, String day, int slot, String user) {

        if (!rooms.containsKey(room)) {
            System.out.println("Room does not exist");
            return;
        }

        Classroom c = rooms.get(room);
        int dayIndex = getDayIndex(day);

        if (dayIndex == -1) {
            System.out.println("Invalid day");
            return;
        }

        // 🔥 THIS is integration point
        if (c.schedule[dayIndex][slot] != null) {
            System.out.println("⚠ Already occupied by timetable: " + c.schedule[dayIndex][slot]);
            return;
        }

        // check previous bookings
        for (String b : bookings) {
            if (b.equals(room + day + slot)) {
                System.out.println("⚠ Already booked");
                return;
            }
        }

        bookings.add(room + day + slot);

        System.out.println("✅ Booking confirmed");
    }

    public void showAll() {

        System.out.println("\nBookings:");

        for (String b : bookings) {
            System.out.println(b);
        }
    }

    int getDayIndex(String d) {

        switch (d.toUpperCase()) {
            case "MONDAY": return 0;
            case "TUESDAY": return 1;
            case "WEDNESDAY": return 2;
            case "THURSDAY": return 3;
            case "FRIDAY": return 4;
            case "SATURDAY": return 5;
        }

        return -1;
    }

    public boolean bookWeekly(String room, String day, int start, int end,
                          String subject, String section) {

    Classroom c = rooms.get(room);
    int d = getDayIndex(day);

    for(int i = start; i <= end; i++) {

        if(c.schedule[d][i] != null) return false;

        c.schedule[d][i] = subject + "-" + section;
    }

    return true;
}

    public boolean bookOneDay(String room, String day, String date,
                          int start, int end,
                          String subject, String section) {

    // For now treat same as weekly (simple version)

    return bookWeekly(room, day, start, end, subject, section);
}

}