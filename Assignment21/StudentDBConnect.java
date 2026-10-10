import java.sql.*;

public class StudentDBConnect {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/Student";
        String user = "root";
        String password = "SURYANSH#MYSQL4514";   // change this

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);

            if (con != null && !con.isClosed()) {
                System.out.println("Connection Status: CONNECTED");
                System.out.println("Student database is connected successfully.");

                // Statement: show the connection is really usable
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM info");
                System.out.println("\nRoll No   Name");
                System.out.println("-------------------");
                while (rs.next()) {
                    System.out.printf("%-9d %s%n", rs.getInt("roll_no"), rs.getString("name"));
                }
                rs.close();
                stmt.close();
            }

            con.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Connection Status: FAILED (driver not found) - " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Connection Status: FAILED - " + e.getMessage());
        }
    }
}