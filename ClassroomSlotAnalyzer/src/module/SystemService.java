package module;

import model.Classroom;
import java.util.HashMap;

public class SystemService {

    private Admin admin;
    private Booking booking;
    private Analyzer analyzer;
    

    public SystemService() {
        admin = new Admin();
    }

    // system initialization
    public void initialize(String path) {
        admin.loadData(path);
        HashMap<String, Classroom> rooms = admin.getRooms();
        booking = new Booking(rooms);
        analyzer = new Analyzer(rooms);
    }

    // booking abstraction
    public void makeBooking(String room, String day, int slot, String user) {
        booking.requestBooking(room, day, slot, user);
    }

    public void showBookings() {
        booking.showAll();
    }

    public void showFreeSlots(String room) {
    analyzer.showFreeSlots(room);
}

public void showOccupiedSlots(String room) {
    analyzer.showOccupiedSlots(room);
}

public void showMostBusyRoom() {
    analyzer.mostBusyRoom();
}
}