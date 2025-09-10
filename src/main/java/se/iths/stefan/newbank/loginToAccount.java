package se.iths.stefan.newbank;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class loginToAccount {
    private static final String URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String USER = "root";
    private static final String PASSWORD = "Steffe05";

    public loginToAccount() {
    }

    //
    // Konstruktor som körs när objektet skapas
    public void login() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Vänligen logga in!");
        System.out.println("Ange användarnamn:");
        String username = scanner.nextLine();

        System.out.println("Ange lösenord:");
        String userPassword = scanner.nextLine();

        if (login(username, userPassword)) {
            System.out.println("Inloggning lyckades!");
        } else {
            System.out.println("Fel användarnamn eller lösenord!");
        }
    }

    // Metod som kontrollerar om användarnamn och lösenord finns i databasen
    public boolean login(String username, String userPassword) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Sätt in användarnamn och lösenord som parametrar i SQL-frågan
            stmt.setString(1, username);
            stmt.setString(2, userPassword);

            // Exekvera SQL-frågan
            ResultSet rs = stmt.executeQuery();

            // Om användaren hittas i databasen
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
//
        // Om ingen användare hittades, returnera false
        return false;
    }

}
