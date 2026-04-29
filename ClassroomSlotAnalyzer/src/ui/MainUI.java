package ui;

import module.Admin;
import module.Booking;
import model.Classroom;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class MainUI extends JFrame {

    private Admin admin = new Admin();
    private Booking booking;

    private JComboBox<String> roomDropdown;
    private JTable table;
    private DefaultTableModel model;

    private JComboBox<String> dayDropdown;
    private JComboBox<String> slotDropdown;
    private JTextField dateField;

    private JRadioButton oneDayBtn, weeklyBtn;

    int getDayIndex(String d) {
        switch (d) {
            case "MONDAY": return 0;
            case "TUESDAY": return 1;
            case "WEDNESDAY": return 2;
            case "THURSDAY": return 3;
            case "FRIDAY": return 4;
            case "SATURDAY": return 5;
        }
        return -1;
    }

    public MainUI(String role) {

        setTitle("Classroom Slot Analyzer");
        setSize(850, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        Font font = new Font("Segoe UI", Font.PLAIN, 13);

        // ===== TOP PANEL =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        JButton uploadBtn = new JButton("Upload CSV");
        JButton showBtn = new JButton("Show Schedule");
        JButton freeBtn = new JButton("Free Slots");
        JButton logoutBtn = new JButton("Logout");

        roomDropdown = new JComboBox<>();

        // Auto-load default timetable if available.
        try {
            File file = new File("src\\data\\titimetable.csv");
            if (!file.exists()) {
                // Fallback when app is launched from a different working directory.
                file = new File("ClassroomSlotAnalyzer\\src\\data\\titimetable.csv");
            }

            if(file.exists()) {
                admin.loadData(file.getPath());
                booking = new Booking(admin.getRooms());

                for(String room : admin.getRooms().keySet()) {
                    roomDropdown.addItem(room);
                }

                System.out.println("Rooms loaded: " + admin.getRooms().size());
            } else {
                JOptionPane.showMessageDialog(this, "Default CSV not found. Please click Upload CSV.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel roleLabel = new JLabel("Logged in as: " + role);

        top.add(uploadBtn);
        top.add(new JLabel("Room:"));
        top.add(roomDropdown);
        top.add(showBtn);
        top.add(freeBtn);
        top.add(roleLabel);
        top.add(logoutBtn);

        add(top, BorderLayout.NORTH);

        // ===== LOGOUT =====
        logoutBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if(confirm == JOptionPane.YES_OPTION) {
                new LoginUI();
                dispose();
            }
        });

        // ===== TABLE =====
      //  String[] cols = {"Day","0","1","2","3","4","5","6","7","8","9"};
         String[] cols = { " DAY ",
            "08:00 - 08:50",
            "08:50 - 09:40",
            "09:50 - 10:40",
            "10:40 - 11:30",
            "11:40 - 12:30",
            "12:30 - 01:20",
            "02:00 - 02:50",
            "02:50 - 03:40",
            "03:50 - 04:40",
            "04:40 - 05:30" };
        model = new DefaultTableModel(cols, 0);

        table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(font);
        table.setEnabled(false);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ===== BOOKING PANEL =====
       JPanel bottom = new JPanel(new GridBagLayout());
bottom.setBorder(BorderFactory.createTitledBorder("Booking Panel"));

GridBagConstraints gbc = new GridBagConstraints();
gbc.insets = new Insets(5,5,5,5);
gbc.fill = GridBagConstraints.HORIZONTAL;

// ===== ROW 1 =====
gbc.gridx = 0; gbc.gridy = 0;
bottom.add(new JLabel("Type:"), gbc);

oneDayBtn = new JRadioButton("One Day");
weeklyBtn = new JRadioButton("Weekly");

ButtonGroup group = new ButtonGroup();
group.add(oneDayBtn);
group.add(weeklyBtn);

gbc.gridx = 1;
bottom.add(oneDayBtn, gbc);

gbc.gridx = 2;
bottom.add(weeklyBtn, gbc);

// ===== ROW 2 =====
gbc.gridx = 0; gbc.gridy = 1;
bottom.add(new JLabel("Day:"), gbc);

dayDropdown = new JComboBox<>(new String[]{
        "MONDAY","TUESDAY","WEDNESDAY",
        "THURSDAY","FRIDAY","SATURDAY"
});

gbc.gridx = 1;
gbc.gridwidth = 2;
bottom.add(dayDropdown, gbc);
gbc.gridwidth = 1;

// ===== ROW 3 =====
gbc.gridx = 0; gbc.gridy = 2;
bottom.add(new JLabel("Date (YYYY-MM-DD):"), gbc);

dateField = new JTextField();

gbc.gridx = 1;
gbc.gridwidth = 2;
bottom.add(dateField, gbc);
gbc.gridwidth = 1;

// ===== ROW 4 =====
gbc.gridx = 0; gbc.gridy = 3;
bottom.add(new JLabel("Slot:"), gbc);

slotDropdown = new JComboBox<>();

String[] slots = {
    "08:00 - 08:50",
    "08:50 - 09:40",
    "09:50 - 10:40",
    "10:40 - 11:30",
    "11:40 - 12:30",
    "12:30 - 01:20",
    "02:00 - 02:50",
    "02:50 - 03:40",
    "03:50 - 04:40",
    "04:40 - 05:30"
};

for(String s : slots) slotDropdown.addItem(s);

gbc.gridx = 1;
bottom.add(slotDropdown, gbc);

JButton bookBtn = new JButton("Book Slot");

gbc.gridx = 2;
bottom.add(bookBtn, gbc);

// ===== ENABLE/DISABLE DATE FIELD =====
oneDayBtn.addActionListener(e -> dateField.setEnabled(true));
weeklyBtn.addActionListener(e -> dateField.setEnabled(false));
dateField.setEnabled(false);

        // ===== ROLE CONTROL =====
        if ("FACULTY".equalsIgnoreCase(role)) {
            // Faculty should not have CSV upload access.
            uploadBtn.setVisible(false);
        }
        if (!"ADMIN".equalsIgnoreCase(role)) {
            add(bottom, BorderLayout.SOUTH);
        } else {
            // Admin should only manage data, not book slots at all.
            bottom.setVisible(false);
        }

        // ===== UPLOAD =====
        uploadBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();

            if(chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();
                admin.loadData(file.getAbsolutePath());

                booking = new Booking(admin.getRooms());

                roomDropdown.removeAllItems();
                for(String room : admin.getRooms().keySet()) {
                    roomDropdown.addItem(room);
                }

                JOptionPane.showMessageDialog(this, "CSV Loaded Successfully");
            }
        });

        // ===== SHOW =====
        showBtn.addActionListener(e -> {

            if(booking == null) {
                JOptionPane.showMessageDialog(this, "No timetable loaded!");
                return;
            }

            String room = (String) roomDropdown.getSelectedItem();
            if(room == null) return;

            Classroom c = admin.getRooms().get(room);

            model.setRowCount(0);

            for(int d=0; d<6; d++) {

                Object[] row = new Object[11];
                row[0] = dayDropdown.getItemAt(d);

                for(int s=0; s<10; s++) {
                    row[s+1] = (c.schedule[d][s] == null) ? "-" : "X";
                }

                model.addRow(row);
            }
        });

        // ===== FREE =====
        freeBtn.addActionListener(e -> {

            if(booking == null) {
                JOptionPane.showMessageDialog(this, "No timetable loaded!");
                return;
            }

            String room = (String) roomDropdown.getSelectedItem();
            String day = (String) dayDropdown.getSelectedItem();

            if(room == null) return;

            int d = getDayIndex(day);
            Classroom c = admin.getRooms().get(room);

            model.setRowCount(0);

            Object[] row = new Object[11];
            row[0] = day;

            for(int s=0; s<10; s++) {
                row[s+1] = (c.schedule[d][s] == null) ? "FREE" : "BUSY";
            }

            model.addRow(row);
        });

        // ===== BOOK =====
        bookBtn.addActionListener(e -> {

            if(booking == null) {
                JOptionPane.showMessageDialog(this, "No timetable loaded!");
                return;
            }

            String room = (String) roomDropdown.getSelectedItem();
            String day = (String) dayDropdown.getSelectedItem();
            String date = dateField.getText();
            int slot = slotDropdown.getSelectedIndex();
            if (slot < 0) {
                JOptionPane.showMessageDialog(this, "Select a slot!");
                return;
            }

            if(oneDayBtn.isSelected() && date.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter date!");
                return;
            }

            boolean success;

            if(weeklyBtn.isSelected()) {
                success = booking.bookWeekly(room, day, slot, slot, "Extra", "A");
            } else {
                success = booking.bookOneDay(room, day, date, slot, slot, "Extra", "A");
            }

            JOptionPane.showMessageDialog(
                    this,
                    success ? "Booking Successful" : "Conflict Detected"
            );
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}