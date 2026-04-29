package ui;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class LoginUI extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public LoginUI() {

        setTitle("Login");
        setSize(300,200);
        setLayout(new GridLayout(3,2));

        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        JButton loginBtn = new JButton("Login");
        add(new JLabel(""));
        add(loginBtn);

        loginBtn.addActionListener(e -> login());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void login() {

        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();

        String role = authenticate(user, pass);
        if (role != null) {
            JOptionPane.showMessageDialog(this, role + " Login");
            new MainUI(role);
            dispose();
            return;
        }

        JOptionPane.showMessageDialog(this, "Invalid Login");
    }

    private String authenticate(String username, String password) {
        File usersFile = new File("src\\data\\users.txt");
        if (!usersFile.exists()) {
            usersFile = new File("ClassroomSlotAnalyzer\\src\\data\\users.txt");
        }

        if (!usersFile.exists()) {
            JOptionPane.showMessageDialog(this, "users.txt not found.");
            return null;
        }

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(usersFile), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                String[] parts = line.split(",", 3);
                if (parts.length < 3) {
                    continue;
                }

                String fileUser = clean(parts[0]);
                String filePass = clean(parts[1]);
                String fileRole = clean(parts[2]).toUpperCase(Locale.ROOT);

                if (fileUser.equalsIgnoreCase(username) && filePass.equals(password)) {
                    return fileRole;
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to read users file.");
        }

        return null;
    }

    private String clean(String value) {
        return value
                .replace("\uFEFF", "")
                .replaceAll("[\\p{Cf}\\p{Cc}]", "")
                .trim();
    }
} 
    
