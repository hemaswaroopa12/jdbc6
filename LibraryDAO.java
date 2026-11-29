
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryDAO {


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
                System.out.println("Book Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

  
    public void displayBooks() {

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n----- All Books -----");

            while (rs.next()) {

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

                System.out.println("---------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void searchBook(int bookId) {

        String sql = "SELECT * FROM books WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\nBook Found!");

                    System.out.println("Book ID: " +
                        rs.getInt("bookId"));

                    System.out.println("Book Name: " +
                        rs.getString("bookName"));

                    System.out.println("Author: " +
                        rs.getString("author"));

                    System.out.println("Available Copies: " +
                        rs.getInt("availableCopies"));

                } else {
                    System.out.println("Book Not Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

   
    public void registerMember(LibraryMember member) {

        String sql = "INSERT INTO members VALUES (?, ?, ?)";

        String memberType;

        if (member instanceof StudentMember) {
            memberType = "Student";
        } else {
            memberType = "Faculty";
        }

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, memberType);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Member Registered Successfully!");
                System.out.println("Borrow Limit: " +
                    member.calculateBorrowLimit());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

 
    public void issueBook(int bookId) {

        String sql =
            "UPDATE books SET availableCopies = " +
            "availableCopies - 1 " +
            "WHERE bookId = ? AND availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Issued Successfully!");
            } else {
                System.out.println(
                    "Book Not Found or No Copies Available!"
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int bookId) {

        String sql =
            "UPDATE books SET availableCopies = " +
            "availableCopies + 1 WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book Returned Successfully!");
            } else {
                System.out.println("Book Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    public void displayAvailableBooks() {

        String sql =
            "SELECT * FROM books WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n----- Available Books -----");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Book ID: " +
                    rs.getInt("bookId"));

                System.out.println("Book Name: " +
                    rs.getString("bookName"));

                System.out.println("Author: " +
                    rs.getString("author"));

                System.out.println("Available Copies: " +
                    rs.getInt("availableCopies"));

                System.out.println("--------------------------");
            }

            if (!found) {
                System.out.println("No Available Books!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
