package module;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;

public class Auth {

    private HashMap<String, String> users = new HashMap<>();
    private HashMap<String, String> roles = new HashMap<>();

    public Auth() {
        loadUsers("src/data/users.txt");
    }

    // load from file
    private void loadUsers(String path) {

        try {
            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;

            while ((line = br.readLine()) != null) {

                String[] p = line.split(",");

                if (p.length != 3) continue;

                String username = p[0].trim();
                String password = p[1].trim();
                String role = p[2].trim();

                users.put(username, password);
                roles.put(username, role);
            }

            br.close();

        } catch (Exception e) {
            System.out.println("Error loading users file");
        }
    }

    public String login(String user, String pass) {

        if (!users.containsKey(user)) return "INVALID";

        if (!users.get(user).equals(pass)) return "INVALID";

        return roles.get(user);
    }
}