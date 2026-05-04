package BankingManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class BankService {

    Scanner sc = new Scanner(System.in);

    public void deposit(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();

            String query = "UPDATE users SET user_balance = user_balance + ? WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, amount);
            ps.setInt(2, userId);

            ps.executeUpdate();

            recordTransaction(userId,"Deposit",amount);

            System.out.println("Deposit Successful!");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void withdraw(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter amount to withdraw: ");
            Double amount = sc.nextDouble();

            String query1 = "SELECT user_balance FROM users WHERE user_id=?";

            PreparedStatement ps1 = con.prepareStatement(query1);
            ps1.setInt(1, userId);

            ResultSet rs = ps1.executeQuery();

            if(rs.next()) {

                Double balance = rs.getDouble("user_balance");

                if(balance >= amount) {

                    String query2 = "UPDATE users SET user_balance = user_balance - ? WHERE user_id=?";

                    PreparedStatement ps2 = con.prepareStatement(query2);
                    ps2.setDouble(1, amount);
                    ps2.setInt(2, userId);

                    ps2.executeUpdate();

                    recordTransaction(userId,"Withdraw",amount);

                    System.out.println("Withdrawal Successful");

                } else {

                    System.out.println("Insufficient Balance");

                }

            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void checkBalance(int userId) {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT user_balance FROM users WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                Double balance = rs.getDouble("user_balance");
                System.out.println("Current Balance: " + balance);

            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void transferMoney(int senderId) {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Receiver User ID: ");
            int receiverId = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            String checkQuery = "SELECT user_balance FROM users WHERE user_id=?";

            PreparedStatement ps = con.prepareStatement(checkQuery);
            ps.setInt(1, senderId);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                double balance = rs.getDouble("user_balance");

                if(balance >= amount) {

                    String deduct = "UPDATE users SET user_balance = user_balance - ? WHERE user_id=?";
                    PreparedStatement ps1 = con.prepareStatement(deduct);
                    ps1.setDouble(1, amount);
                    ps1.setInt(2, senderId);
                    ps1.executeUpdate();

                    String add = "UPDATE users SET user_balance = user_balance + ? WHERE user_id=?";
                    PreparedStatement ps2 = con.prepareStatement(add);
                    ps2.setDouble(1, amount);
                    ps2.setInt(2, receiverId);
                    ps2.executeUpdate();

                    recordTransaction(senderId,"Transfer",amount);

                    System.out.println("Transfer Successful!");

                } else {

                    System.out.println("Insufficient Balance");

                }

            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    private void recordTransaction(int userId,String type,double amount) {

        try {

            Connection conn = DBConnection.getConnection();

            String query = "INSERT INTO transactions(user_id,transaction_type,transaction_amount) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}