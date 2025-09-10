package se.iths.stefan.newbank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class createAccount {
    private String url = "jdbc:mysql://localhost:3306/mydb";  // Korrigerad URL
    private String user = "root";
    private String password = "Steffe05";


    public String getUrl() {
        return url;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    //
    public void create() {
        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Ansluten till databas");

            Scanner scanner = new Scanner(System.in);

            System.out.println("Ange username: ");
            String username = scanner.nextLine();

            System.out.println("Ange password: ");
            String userPassword = scanner.nextLine();

            String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, userPassword);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Ny användare sparad i databasen!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}//
