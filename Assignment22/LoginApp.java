import java.sql.*;
import java.util.Scanner;

public class LoginApp {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine().trim();
        System.out.print("Enter password: ");
        String password = sc.nextLine().trim();

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Parameters are bound separately from the SQL text
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("\nLogin successful. Welcome, " + rs.getString("username") + "!");
                } else {
                    System.out.println("\nLogin failed. Invalid username or password.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }sc.close();
    }
}