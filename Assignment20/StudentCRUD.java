import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to database.");

            while (true) {
                System.out.println("\n===== Student Management =====");
                System.out.println("1. Insert student");
                System.out.println("2. View all students");
                System.out.println("3. Update student");
                System.out.println("4. Delete student");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1: insertStudent(con, sc); break;
                    case 2: viewStudents(con); break;
                    case 3: updateStudent(con, sc); break;
                    case 4: deleteStudent(con, sc); break;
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
    static void insertStudent(Connection con, Scanner sc) {
        try {
            System.out.print("Roll number: ");
            int roll = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Course: ");
            String course = sc.nextLine();
            System.out.print("Marks: ");
            double marks = Double.parseDouble(sc.nextLine().trim());

            String sql = "INSERT INTO student_record (roll_no, name, course, marks) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, roll);
                ps.setString(2, name);
                ps.setString(3, course);
                ps.setDouble(4, marks);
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
    static void viewStudents(Connection con) {
        String sql = "SELECT * FROM student_record";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.printf("%-10s %-15s %-12s %-8s%n", "Roll No", "Name", "Course", "Marks");
            System.out.println("------------------------------------------------");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-10d %-15s %-12s %-8.2f%n",
                        rs.getInt("roll_no"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("marks"));
            }
            if (!found) System.out.println("No records found.");
        } catch (SQLException e) {
            System.out.println("View failed: " + e.getMessage());
        }
    }

    // UPDATE
    static void updateStudent(Connection con, Scanner sc) {
        try {
            System.out.print("Roll number to update: ");
            int roll = Integer.parseInt(sc.nextLine().trim());
            System.out.print("New name: ");
            String name = sc.nextLine();
            System.out.print("New course: ");
            String course = sc.nextLine();
            System.out.print("New marks: ");
            double marks = Double.parseDouble(sc.nextLine().trim());

            String sql = "UPDATE student_record SET name = ?, course = ?, marks = ? WHERE roll_no = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, course);
                ps.setDouble(3, marks);
                ps.setInt(4, roll);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Record updated." : "No student found with roll number " + roll);
            }
        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        }
    }

    // DELETE
    static void deleteStudent(Connection con, Scanner sc) {
        try {
            System.out.print("Roll number to delete: ");
            int roll = Integer.parseInt(sc.nextLine().trim());

            String sql = "DELETE FROM student_record WHERE roll_no = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, roll);
                int rows = ps.executeUpdate();
                System.out.println(rows > 0 ? "Record deleted." : "No student found with roll number " + roll);
            }
        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        }
    }
}