import java.sql.*;
import java.util.Scanner;

public class EmployeeResultSet {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement(
                     ResultSet.TYPE_SCROLL_INSENSITIVE,
                     ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = stmt.executeQuery(
                     "SELECT emp_id, emp_name, department, salary FROM employee ORDER BY emp_id")) {

            // Count the rows using last() and getRow(), then go back before the first row
            rs.last();
            int total = rs.getRow();
            rs.beforeFirst();

            if (total == 0) {
                System.out.println("No employee records found.");
                return;
            }

            System.out.println("Total employees: " + total + "\n");

            int count = 0;
            while (rs.next()) {
                count++;
                System.out.println("----- Record " + count + " of " + total + " -----");
                System.out.println("Employee ID : " + rs.getInt("emp_id"));
                System.out.println("Name        : " + rs.getString("emp_name"));
                System.out.println("Department  : " + rs.getString("department"));
                System.out.printf("Salary      : %.2f%n", rs.getDouble("salary"));

                if (count < total) {
                    System.out.print("\nPress Enter for next record...");
                    sc.nextLine();
                    System.out.println();
                }
            }
            System.out.println("\nEnd of records.");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }sc.close();
    }
}