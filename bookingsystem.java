

package booking;

import java.time.LocalTime;
import java.util.ArrayList;

// TimeSlot class
class TimeSlot {
    LocalTime start, end;

    TimeSlot(LocalTime s, LocalTime e) {
        start = s;
        end = e;
    }

    boolean overlaps(TimeSlot other) {
        return start.isBefore(other.end) && end.isAfter(other.start);
    }
}

// Booking class
class Booking {
    String room, day, user;
    TimeSlot slot;

    Booking(String r, String d, TimeSlot s, String u) {
        room = r;
        day = d;
        slot = s;
        user = u;
    }
}

// BookingModule class
class BookingModule {
    ArrayList<Booking> list = new ArrayList<>();

    void requestBooking(String room, String day, TimeSlot newSlot, String user) {

        for (Booking b : list) {
            if (b.room.equals(room) && b.day.equals(day)) {
                if (b.slot.overlaps(newSlot)) {
                    System.out.println("⚠ Conflict with " + b.user);
                    return;
                }
            }
        }

        list.add(new Booking(room, day, newSlot, user));
        System.out.println("✅ Booked successfully");
    }

    void showAll() {
        System.out.println("\nAll Bookings:");

        for (Booking b : list) {
            System.out.println(
                b.room + " | " + b.day + " | " +
                b.slot.start + "-" + b.slot.end +
                " | " + b.user
            );
        }
    }
}