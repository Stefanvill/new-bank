package se.iths.stefan.newbank;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage {

    private static final String URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String USER = "root";
    private static final String PASSWORD = "Steffe05";

    // Constructor for login GUI
    public LoginPage() {
        JFrame frame = new JFrame("Banking System - Login");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 0;
        JTextField usernameField = new JTextField(15);
        panel.add(usernameField, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = 1;
        JPasswordField passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        // Buttons
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(buttonPanel, gbc);

        frame.add(panel);
        frame.setVisible(true);

        // --- Action listeners ---

        loginButton.addActionListener(e -> {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            User user = loginAndGetInfo(username, password);
            if (user != null) {
                JOptionPane.showMessageDialog(frame, "Login successful!");
                frame.dispose(); // close login window
                showUserInfo(user); // show user info window
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        registerButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Redirecting to registration page...");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginPage::new);
    }

    // Method to check login and return user info
    public User loginAndGetInfo(String username, String userPassword) {
        String sql = "SELECT username, balance FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, userPassword);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String user = rs.getString("username");
                double balance = rs.getDouble("balance");
                return new User(user, balance);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null; // login failed
    }

    // Method to display user info in a new window
    private void showUserInfo(User user) {
        JFrame infoFrame = new JFrame("User Info");
        infoFrame.setSize(300, 200);
        infoFrame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel usernameLabel = new JLabel("Username: " + user.username);
        JLabel balanceLabel = new JLabel("Balance: $" + user.balance);

        panel.add(usernameLabel);
        panel.add(balanceLabel);

        infoFrame.add(panel);
        infoFrame.setVisible(true);
    }

    //
    // Simple User class to hold user info
    static class User {
        String username;
        double balance;

        User(String username, double balance) {
            this.username = username;
            this.balance = balance;
        }
    }
}
