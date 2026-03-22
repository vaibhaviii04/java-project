package booking;

import java.time.LocalTime;
import java.util.ArrayList;

class TimeSlot {
    LocalTime start, end;

    TimeSlot(LocalTime s, LocalTime e) {
        start = s;
        end = e;
    }

    boolean overlaps(TimeSlot other) {
        return start.isBefore(other.end) && end.isAfter(other.start);
    }

    @Override
    public String toString() {
        return start + "-" + end;
    }
}

// Booking class
class Booking {
    String room, day, user;
    String type;   // "one" or "permanent"
    String date;   // only for one-day booking
    TimeSlot slot;

    Booking(String r, String d, TimeSlot s, String u, String t, String dt) {
        room = r;
        day = d;
        slot = s;
        user = u;
        type = t;
        date = dt;
    }
}

// BookingModule class
class BookingModule {
    ArrayList<Booking> list = new ArrayList<>();

    void requestBooking(String room, String day, TimeSlot newSlot,
                        String user, String type, String date) {

        for (Booking b : list) {

            if (b.room.equals(room)) {

                boolean conflict = false;

                if (b.type.equals("permanent") && type.equals("permanent")) {
                    conflict = b.day.equals(day) && b.slot.overlaps(newSlot);
                } else if (b.type.equals("one") && type.equals("one")) {
                    conflict = b.date.equals(date) && b.slot.overlaps(newSlot);
                } else if (b.type.equals("permanent") && type.equals("one")) {
                    conflict = b.day.equals(day) && b.slot.overlaps(newSlot);
                } else if (b.type.equals("one") && type.equals("permanent")) {
                    conflict = b.day.equals(day) && b.slot.overlaps(newSlot);
                }

                if (conflict) {
                    System.out.println("⚠ Conflict with " + b.user + 
                        " in " + b.room + " on " + (b.type.equals("one") ? b.date : b.day) +
                        " " + b.slot);
                    return;
                }
            }
        }

        list.add(new Booking(room, day, newSlot, user, type, date));
        System.out.println("✅ Booking done!");
    }

    void showAll() {
        System.out.println("\n=== All Bookings ===");

        for (Booking b : list) {
            if (b.type.equals("one")) {
                System.out.println(b.room + " | " + b.day + " | " + b.date + " | " +
                        b.slot + " | " + b.user);
            } else {
                System.out.println(b.room + " | " + b.day + " (Permanent) | " + b.slot +
                        " | " + b.user);
            }
        }
    }
}