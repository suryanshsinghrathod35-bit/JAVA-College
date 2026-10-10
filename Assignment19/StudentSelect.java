import java.sql.*;

public class StudentSelect {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sit_college";
        String user = "root";
        String password = "SURYANSH#MYSQL4514";  

        try {
            // 1. Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database.\n");

            // 3. Create statement and execute SELECT
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            // 4. Process the ResultSet
            System.out.printf("%-10s %-15s %-10s %-8s%n", "Roll No", "Name", "Branch", "Marks");
            System.out.println("------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-10d %-15s %-10s %-8.2f%n",
                        rs.getInt("roll_no"),
                        rs.getString("name"),
                        rs.getString("branch"),
                        rs.getDouble("marks"));
            }

            // 5. Close resources
            rs.close();
            stmt.close();
            con.close();
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}