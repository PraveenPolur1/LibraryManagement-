package library;

import java.sql.*;
import java.util.Scanner;

public class MemberDAO {
    Scanner sc = new Scanner(System.in);

    public void addMember() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();

            String sql = "INSERT INTO members (name, email) VALUES (?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.executeUpdate();
            System.out.println("Member added successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewMembers() {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM members";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " +
                                   rs.getString("name") + " (" +
                                   rs.getString("email") + ")");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

