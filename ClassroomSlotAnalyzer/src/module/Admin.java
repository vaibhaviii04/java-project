package module;

import model.Classroom;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;

public class Admin {
    HashMap<String, Classroom> rooms = new HashMap<>();
    public void loadData(String path) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] p = line.split(",");

                // validation: correct fields
                if (p.length != 6) {
                    System.out.println("Invalid row skipped");
                    continue;
                }

                String room = p[0].trim();
                String day = p[1].trim();

                if (room.equalsIgnoreCase("Room") && day.equalsIgnoreCase("Day")) {
                    continue;
                }

                int start = Integer.parseInt(p[2]);
                int end = Integer.parseInt(p[3]);
                String subject = p[4].trim();
                String section = p[5].trim();

                int dayIndex = getDayIndex(day);

                // validation: day
                if (dayIndex == -1) {
                    System.out.println("Invalid day");
                    continue;
                }

                // create classroom if not exists
                if (!rooms.containsKey(room)) {
                    rooms.put(room, new Classroom(room));
                }

                Classroom c = rooms.get(room);

                // fill all slots (IMPORTANT for labs)
                for (int i = start; i <= end; i++) {

                    // validation: slot range
                    if (i < 0 || i >= 10) {
                        System.out.println("Invalid slot");
                        continue;
                    }

                    // conflict detection
                    if (c.schedule[dayIndex][i] != null) {
                        System.out.println("Conflict in " + room + " at slot " + i);
                        continue;
                    }

                    c.schedule[dayIndex][i] = subject + "-" + section;
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading CSV from: " + path);
            System.out.println(e.getMessage());
        }
    }

    // helper function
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

    public HashMap<String, Classroom> getRooms() {
        return rooms;
    }
}
