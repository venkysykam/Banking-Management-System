package BankingManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class UserService {

    Scanner sc = new Scanner(System.in);

    public int register() {

    try {

        Connection con = DBConnection.getConnection();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String checkQuery = "SELECT * FROM users WHERE user_email=?";
        PreparedStatement checkPs = con.prepareStatement(checkQuery);
        checkPs.setString(1, email);

        ResultSet rs = checkPs.executeQuery();

        if(rs.next()) {
            System.out.println("User already exists with this email!");
            return -1;
        }

        String query = "INSERT INTO users(user_name,user_email,user_password,user_balance) VALUES(?,?,?,0)";

        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, password);

        ps.executeUpdate();

        System.out.println("Registration Successful!");

    } catch(Exception e) {
        e.printStackTrace();
    }

    return -1;
}
   

public int login() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query = "SELECT * FROM users WHERE user_email=? AND user_password=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                int userId = rs.getInt("user_id");
                System.out.println("Login Successful!");
                return userId;

            } else {

                System.out.println("Invalid Credentials");

            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return -1;
    }
}
