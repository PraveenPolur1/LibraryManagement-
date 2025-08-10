package library;
import java.sql.*;
import java.util.Scanner;

public class BookDAO {
    private Scanner sc = new Scanner(System.in);

    public void addBook() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("\n=== Add New Book ===");
            System.out.print("Enter title: ");
            String title = sc.nextLine().trim();

            System.out.print("Enter author: ");
            String author = sc.nextLine().trim();

            System.out.print("Enter quantity: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            int quantity = sc.nextInt();
            sc.nextLine(); // clear buffer

            String sql = "INSERT INTO books (title, author, quantity) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setInt(3, quantity);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Book added successfully.");
            }
        } catch (Exception e) {
            System.err.println("❌ Error adding book: " + e.getMessage());
        }
    }

    public void viewBooks() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.println("\n=== Book List ===");
            String sql = "SELECT * FROM books";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-3d %-30s %-20s (Qty: %d)%n",
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("quantity"));
            }

            if (!found) {
                System.out.println("No books found in the library.");
            }
        } catch (Exception e) {
            System.err.println("❌ Error fetching books: " + e.getMessage());
        }
    }
}
