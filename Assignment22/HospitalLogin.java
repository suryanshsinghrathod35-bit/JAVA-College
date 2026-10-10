import java.sql.*;
import java.util.Scanner;

public class HospitalLogin {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Hospital Staff Login =====");
        System.out.print("Login ID: ");
        String loginId = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        String sql = "SELECT name, role FROM hospital_staff WHERE login_id = ? AND password = ?";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, loginId);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String name = rs.getString("name");
                    String role = rs.getString("role");

                    System.out.println("\nAuthentication successful.");
                    System.out.println("Welcome, " + name + " (" + role + ")");

                    // Access message based on role
                    switch (role) {
                        case "Doctor":
                            System.out.println("Access granted: patient records, prescriptions and diagnosis.");
                            break;
                        case "Nurse":
                            System.out.println("Access granted: patient vitals, medication schedule and ward details.");
                            break;
                        default:
                            System.out.println("Access granted: administrative dashboard.");
                    }
                } else {
                    System.out.println("\nAccess denied. Invalid login ID or password.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }sc.close();
    }
}