package se.iths.stefan.newbank;

import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        createAccount create = new createAccount();
        loginToAccount login = new loginToAccount();

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(900,600);
        frame.setLocationRelativeTo(null);
        //


        //login.login();
        //create.create();


    }
}
