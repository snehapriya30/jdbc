package Day6hw;
import java.sql.*;
import java.util.*;

public class Book {
    static class BookManagment {
        int id, copies;
        String name, author, category;

        BookManagment(int id, String name, String author, String category, int copies) {
            this.id = id;
            this.name = name;
            this.author = author;
            this.category = category;
            this.copies = copies;
        }

        public String toString() {
            return id + " " + name + " " + author + " " + category + " " + copies;
        }
    }

    public static void main(String[] args) {
        ArrayList<Book> list = new ArrayList<>();
        HashSet<String> authors = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "sneha955")) {

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM books");

            while (rs.next()) {
                Book b = new BookManagment(rs.getInt(1), rs.getString(2),
                        rs.getString(3), rs.getString(4), rs.getInt(5));
                list.add(b);
                authors.add(b.author);
            }

            System.out.println("All Books:");
            list.forEach(System.out::println);
            System.out.println("Authors: " + authors);

            System.out.print("Enter book ID to search: ");
            int id = sc.nextInt();
            for (Book b : list)
                if (b.id == id) System.out.println(b);

            sc.nextLine();
            System.out.print("Enter category: ");
            String category = sc.nextLine();
            for (Book b : list)
                if (b.category.equalsIgnoreCase(category))
                    System.out.println(b);

            System.out.print("Enter book ID and new copies: ");
            int uid = sc.nextInt(), copies = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE books SET available_copies=? WHERE book_id=?");
            ps.setInt(1, copies);
            ps.setInt(2, uid);

            if (ps.executeUpdate() > 0) {
                for (Book b : list)
                    if (b.id == uid) b.copies = copies;
                System.out.println("Book Updated");
            }

            System.out.print("Enter book ID to delete: ");
            int did = sc.nextInt();

            ps = con.prepareStatement("DELETE FROM books WHERE book_id=?");
            ps.setInt(1, did);

            if (ps.executeUpdate() > 0) {
                list.removeIf(b -> b.id == did);
                authors.clear();
                for (Book b : list) authors.add(b.author);
                System.out.println("Book Deleted");
            }

            System.out.println("Final Book List:");
            list.forEach(System.out::println);
            System.out.println("Authors: " + authors);

        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
