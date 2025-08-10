package library;

import java.sql.*;
import java.time.LocalDate;
import java.util.Scanner;

public class IssueDAO {
    Scanner sc = new Scanner(System.in);

    public void issueBook() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter book ID: ");
            int bookId = sc.nextInt();
            System.out.print("Enter member ID: ");
            int memberId = sc.nextInt();

            String checkQty = "SELECT quantity FROM books WHERE id = ?";
            PreparedStatement checkStmt = conn.prepareStatement(checkQty);
            checkStmt.setInt(1, bookId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next() && rs.getInt("quantity") > 0) {
                String sql = "INSERT INTO issued_books (book_id, member_id, issue_date) VALUES (?, ?, ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, bookId);
                stmt.setInt(2, memberId);
                stmt.setDate(3, Date.valueOf(LocalDate.now()));
                stmt.executeUpdate();

                String updateQty = "UPDATE books SET quantity = quantity - 1 WHERE id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateQty);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();

                System.out.println("Book issued successfully.");
            } else {
                System.out.println("Book not available.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook() {
        try (Connection conn = DBConnection.getConnection()) {
            System.out.print("Enter issued record ID: ");
            int issueId = sc.nextInt();

            String sql = "UPDATE issued_books SET return_date = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDate(1, Date.valueOf(LocalDate.now()));
            stmt.setInt(2, issueId);
            stmt.executeUpdate();

            String getBookId = "SELECT book_id FROM issued_books WHERE id = ?";
            PreparedStatement getStmt = conn.prepareStatement(getBookId);
            getStmt.setInt(1, issueId);
            ResultSet rs = getStmt.executeQuery();

            if (rs.next()) {
                int bookId = rs.getInt("book_id");
                String updateQty = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateQty);
                updateStmt.setInt(1, bookId);
                updateStmt.executeUpdate();
            }
            System.out.println("Book returned successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

