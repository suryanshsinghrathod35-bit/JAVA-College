import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to database.");

            while (true) {
                System.out.println("\n===== Employee Management =====");
                System.out.println("1. Insert employee");
                System.out.println("2. View all employees");
                System.out.println("3. Update employee");
                System.out.println("4. Delete employee");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1: insertEmployee(con, sc); break;
                    case 2: viewEmployees(con); break;
                    case 3: updateEmployee(con, sc); break;
                    case 4: deleteEmployee(con, sc); break;
                    case 5:
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }

    // CREATE
    static void insertEmployee(Connection con, Scanner sc) {
        try {
            System.out.print("Employee ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Department: ");
            String dept = sc.nextLine();
            System.out.print("Salary: ");
            double salary = Double.parseDouble(sc.nextLine().trim());

            String sql = "INSERT INTO employee (emp_id, emp_name, department, salary) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, dept);
                ps.setDouble(4, salary);
                int rows = ps.executeUpdate();
                System.out.println(rows + " record inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        }
    }

    // READ
    static void viewEmployees(Connection con) {
        String sql = "SELECT * FROM employee";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.printf("%-8s %-15s %-15s %-10s%n", "ID", "Name", "Department", "Salary");
            System.out.println("------------------------------------------------");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-8d %-15s %-15s %-10.2f%n",
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("department"),
                        rs.getDouble("salary"));
            }
            if (!found) System.out.println("No records found.");
        } catch (SQLException e) {
            System.out.println("View failed: " + e.getMessage());
        }
    }

    // UPDATE
    static void updateEmployee(Connection con, Scanner sc) {
        try {
            System.out.print("Employee ID to update: ");
            int id = Integer.parseInt(sc.nextLine().trim());
            System.out.print("New name: ");
            String name = sc.nextLine();
            System.out.print("New department: ");
            String dept = sc.nextLine();
            System.out.print("New salary: ");
            double salary = Double.parseDouble(sc.nextLine().trim());

            String sql = "UPDATE employee SET emp_name = ?, department = ?, salary = ? WHERE emp_id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, dept);
                ps.setDouble(3, salary);
                ps.setInt(4, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Record updated." : "No employee found with ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        }
    }

    // DELETE
    static void deleteEmployee(Connection con, Scanner sc) {
        try {
            System.out.print("Employee ID to delete: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            String sql = "DELETE FROM employee WHERE emp_id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Record deleted." : "No employee found with ID " + id);
            }
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        }
    }
}