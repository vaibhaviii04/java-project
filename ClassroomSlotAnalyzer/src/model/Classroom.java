package model;

public class Classroom {

    public String room;
    public String[][] schedule;

    public Classroom(String r) {
        room = r;
        schedule = new String[6][10]; // 6 days, 10 slots
    }
}