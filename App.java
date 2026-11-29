import java.sql.*;
class App {
    public static void main(String[] args) {
        // url
        String url = "jdbc:mysql://localhost:3306/clg";
        String username = "root";
        String password = "sneha955";
        try {
            Connection c = DriverManager.getConnection(url, username, password);
            System.out.println("Database connected");
            String query="insert into clg values (?,?,?,?)";
            PreparedStatement ps=c.prepareStatement(query);
            ps.setInt(1,102);
            ps.setString(2,"priya");
            ps.setString(3,"EEE");
            ps.setInt(4,22);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error!!!!");
            e.printStackTrace();
        }
    }

}