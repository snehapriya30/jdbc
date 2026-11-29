package LSM;
import java.sql.*;

public class LibraryDAO {

    public void addBook(Book b) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO books VALUES(?,?,?,?)");

        ps.setInt(1, b.getBookId());
        ps.setString(2, b.getBookName());
        ps.setString(3, b.getAuthor());
        ps.setInt(4, b.getAvailableCopies());

        ps.executeUpdate();
        con.close();
        System.out.println("Book Added!");
    }

    public void displayBooks() throws Exception {
        Connection con = DBConnection.getConnection();
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM books");

        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getInt(4));

        con.close();
    }
    public void searchBook(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM books WHERE bookId=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getInt(4));
        else
            System.out.println("Book Not Found");

        con.close();
    }

    public void registerMember(Lm m, String type) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO members VALUES(?,?,?)");

        ps.setInt(1, m.getMemberId());
        ps.setString(2, m.getMemberName());
        ps.setString(3, type);

        ps.executeUpdate();
        con.close();

        System.out.println("Member Registered!");
        System.out.println("Borrow Limit: " + m.calculateBorrowLimit());
    }

    public void updateCopies(int id, int change) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET availableCopies=availableCopies+? " +
            "WHERE bookId=? AND availableCopies+?>=0");

        ps.setInt(1, change);
        ps.setInt(2, id);
        ps.setInt(3, change);

        if (ps.executeUpdate() > 0)
            System.out.println("Book Copies Updated!");
        else
            System.out.println("Book Not Found or No Copies Available");

        con.close();
    }
    public void availableBooks() throws Exception {
        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement().executeQuery(
            "SELECT * FROM books WHERE availableCopies>0");

        System.out.println("\nAvailable Books:");
        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getInt(4));

        con.close();
    }
}
