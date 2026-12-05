
import java.sql.*;

public class LibraryDAO {

    // 1. INSERT BOOK
    public void addBook(Book book) {

        String sql = "INSERT INTO books VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getAvailableCopies());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book added successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. DISPLAY ALL BOOKS
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("\nBook ID: " +
                        rs.getInt("bookId"));

                System.out.println("Book Name: " +
                        rs.getString("bookName"));

                System.out.println("Author: " +
                        rs.getString("author"));

                System.out.println("Available Copies: " +
                        rs.getInt("availableCopies"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. SEARCH BOOK
    public void searchBook(int bookId) {

        String sql = "SELECT * FROM books WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("Book ID: " +
                            rs.getInt("bookId"));

                    System.out.println("Book Name: " +
                            rs.getString("bookName"));

                    System.out.println("Author: " +
                            rs.getString("author"));

                    System.out.println("Available Copies: " +
                            rs.getInt("availableCopies"));

                } else {
                    System.out.println("Book not found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. REGISTER MEMBER
    public void registerMember(LibraryMember member) {

        String sql = "INSERT INTO members VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, member.getMemberType());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member registered successfully!");
                System.out.println("Borrow limit: " +
                        member.calculateBorrowLimit());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. DISPLAY AVAILABLE BOOKS
    public void viewAvailableBooks() {

        String sql = "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("\nBook ID: " +
                        rs.getInt("bookId"));

                System.out.println("Book Name: " +
                        rs.getString("bookName"));

                System.out.println("Author: " +
                        rs.getString("author"));

                System.out.println("Available Copies: " +
                        rs.getInt("availableCopies"));
            }

            if (!found) {
                System.out.println("No books available!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 6. ISSUE BOOK
    public boolean issueBook(LibraryMember member, int bookId) {

        String countSql =
                "SELECT COUNT(*) FROM issue_records " +
                "WHERE memberId = ? AND returned = FALSE";

        String stockSql =
                "UPDATE books SET availableCopies = availableCopies - 1 " +
                "WHERE bookId = ? AND availableCopies > 0";

        String insertSql =
                "INSERT INTO issue_records (memberId, bookId) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Check borrowing limit
                try (PreparedStatement ps = con.prepareStatement(countSql)) {

                    ps.setInt(1, member.getMemberId());

                    try (ResultSet rs = ps.executeQuery()) {

                        rs.next();

                        int borrowedCount = rs.getInt(1);

                        if (borrowedCount >= member.calculateBorrowLimit()) {
                            System.out.println("Borrowing limit reached!");
                            con.rollback();
                            return false;
                        }
                    }
                }

                // Reduce available copies
                try (PreparedStatement ps = con.prepareStatement(stockSql)) {

                    ps.setInt(1, bookId);

                    if (ps.executeUpdate() == 0) {
                        System.out.println("Book unavailable or not found!");
                        con.rollback();
                        return false;
                    }
                }

                // Record issue
                try (PreparedStatement ps = con.prepareStatement(insertSql)) {

                    ps.setInt(1, member.getMemberId());
                    ps.setInt(2, bookId);

                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("Book issued successfully!");
                return true;

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 7. RETURN BOOK
    public boolean returnBook(int memberId, int bookId) {

        String findSql =
                "SELECT issueId FROM issue_records " +
                "WHERE memberId = ? AND bookId = ? AND returned = FALSE " +
                "LIMIT 1";

        String returnSql =
                "UPDATE issue_records SET returned = TRUE WHERE issueId = ?";

        String stockSql =
                "UPDATE books SET availableCopies = availableCopies + 1 " +
                "WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                int issueId;

                // Find active issue
                try (PreparedStatement ps = con.prepareStatement(findSql)) {

                    ps.setInt(1, memberId);
                    ps.setInt(2, bookId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            System.out.println("No active issue record found!");
                            con.rollback();
                            return false;
                        }

                        issueId = rs.getInt("issueId");
                    }
                }

                // Mark book as returned
                try (PreparedStatement ps = con.prepareStatement(returnSql)) {

                    ps.setInt(1, issueId);
                    ps.executeUpdate();
                }

                // Increase available copies
                try (PreparedStatement ps = con.prepareStatement(stockSql)) {

                    ps.setInt(1, bookId);
                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("Book returned successfully!");
                return true;

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
