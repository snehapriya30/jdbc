import java.sql.*;
import java.util.Scanner;
public class Task15 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/college_db", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            int ch;
            do {
                System.out.println("\n1.Insert 2.Display 3.Search Student");
                System.out.println("4.Calculate Percentage 5.Update Attendance");
                System.out.println("6.Below 75% 7.Above 90% 8.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();
                switch (ch) {
                    case 1: insert(con); break;
                    case 2: show(con, "SELECT * FROM attendance"); break;
                    case 3:
                        System.out.print("Student ID: ");
                        show(con, "SELECT * FROM attendance WHERE student_id=" + sc.nextInt());
                        break;
                    case 4:
                        show(con, "SELECT student_name, (attended_classes*100.0/total_classes) AS percentage FROM attendance");
                        break;
                    case 5: update(con); break;
                    case 6: show(con, "SELECT * FROM attendance WHERE attendance_percentage<75"); break;
                    case 7: show(con, "SELECT * FROM attendance WHERE attendance_percentage>90"); break;
                    case 8: System.out.println("Program Closed."); break;
                    default: System.out.println("Invalid Choice!");
                }
            } while (ch != 8);
        } catch (Exception e) { e.printStackTrace(); }
    }
    static void insert(Connection con) throws SQLException {
        System.out.print("Attendance ID, Student ID: ");
        int aid = sc.nextInt(), sid = sc.nextInt();
        sc.nextLine();
        System.out.print("Student Name: ");
        String name = sc.nextLine();
        System.out.print("Total Classes, Attended Classes: ");
        int total = sc.nextInt(), attended = sc.nextInt();
        double per = attended * 100.0 / total;
        PreparedStatement ps = con.prepareStatement("INSERT INTO attendance VALUES(?,?,?,?,?,?)");
        ps.setInt(1, aid); ps.setInt(2, sid); ps.setString(3, name);
        ps.setInt(4, total); ps.setInt(5, attended); ps.setDouble(6, per);
        System.out.println(ps.executeUpdate() > 0 ? "Inserted Successfully!" : "Failed!");
    }

    static void update(Connection con) throws SQLException {
        System.out.print("Student ID: ");
        int id = sc.nextInt();
        System.out.print("Attended this class? (1=Yes, 0=No): ");
        int present = sc.nextInt();
        String sql = "UPDATE attendance SET total_classes=total_classes+1, " +
            "attended_classes=attended_classes+?, " +
            "attendance_percentage=(attended_classes*100.0/total_classes) WHERE student_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, present); ps.setInt(2, id);
        System.out.println(ps.executeUpdate() > 0 ? "Attendance Updated!" : "Student Not Found!");
    }

    static void show(Connection con, String sql) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery(sql);
        boolean found = false;
        while (rs.next()) {
            found = true;
            if (rs.getMetaData().getColumnCount() == 2) {
                System.out.println(rs.getString(1) + " : " + rs.getDouble(2) + "%");
            } else {
                System.out.println(rs.getInt(1) + " | " + rs.getInt(2) +
                    " | " + rs.getString(3) + " | " + rs.getInt(4) +
                    " | " + rs.getInt(5) + " | " + rs.getDouble(6) + "%");
            }
        }
        if (!found) System.out.println("No Records Found!");
    }
}
