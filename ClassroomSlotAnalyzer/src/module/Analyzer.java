package module;

import model.Classroom;
import java.util.HashMap;

public class Analyzer {

    HashMap<String, Classroom> rooms;

    public Analyzer(HashMap<String, Classroom> rooms) {
        this.rooms = rooms;
    }

    // 1. Show free slots of a room
    public void showFreeSlots(String room) {

        if (!rooms.containsKey(room)) {
            System.out.println("Room not found");
            return;
        }

        Classroom c = rooms.get(room);

        System.out.println("\nFree slots for " + room + ":");

        for (int d = 0; d < 6; d++) {

            for (int s = 0; s < 10; s++) {

                if (c.schedule[d][s] == null) {
                    System.out.println(getDayName(d) + " Slot " + s);
                }
            }
        }
    }

    // 2. Show occupied slots
    public void showOccupiedSlots(String room) {

        if (!rooms.containsKey(room)) {
            System.out.println("Room not found");
            return;
        }

        Classroom c = rooms.get(room);

        System.out.println("\nOccupied slots for " + room + ":");

        for (int d = 0; d < 6; d++) {

            for (int s = 0; s < 10; s++) {

                if (c.schedule[d][s] != null) {
                    System.out.println(
                        getDayName(d) + " Slot " + s + " → " + c.schedule[d][s]
                    );
                }
            }
        }
    }

    // 3. Find most busy room
    public void mostBusyRoom() {

        String bestRoom = "";
        int max = 0;

        for (String room : rooms.keySet()) {

            Classroom c = rooms.get(room);
            int count = 0;

            for (int d = 0; d < 6; d++) {
                for (int s = 0; s < 10; s++) {
                    if (c.schedule[d][s] != null) {
                        count++;
                    }
                }
            }

            if (count > max) {
                max = count;
                bestRoom = room;
            }
        }

        System.out.println("\nMost busy room: " + bestRoom + " (" + max + " slots)");
    }

    // helper
    String getDayName(int d) {

        switch (d) {
            case 0: return "Monday";
            case 1: return "Tuesday";
            case 2: return "Wednesday";
            case 3: return "Thursday";
            case 4: return "Friday";
            case 5: return "Saturday";
        }

        return "";
    }
}