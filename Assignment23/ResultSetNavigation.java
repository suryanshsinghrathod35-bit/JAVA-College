import java.sql.*;

public class ResultSetNavigation {
    static final String URL = "jdbc:mysql://localhost:3306/sit_college";
    static final String USER = "root";
    static final String PASSWORD = "SURYANSH#MYSQL4514";   // change this

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = con.createStatement(
                     ResultSet.TYPE_SCROLL_INSENSITIVE,
                     ResultSet.CONCUR_READ_ONLY);
             ResultSet rs = stmt.executeQuery("SELECT * FROM student ORDER BY roll_no")) {

            // 1. Forward navigation: next() one record at a time
            System.out.println("=== Forward using next() ===");
            while (rs.next()) {
                show(rs);
            }

            // 2. Backward navigation: previous() from the end
            System.out.println("\n=== Backward using previous() ===");
            while (rs.previous()) {
                show(rs);
            }

            // 3. Jump methods
            System.out.println("\n=== Jump methods ===");
            if (rs.first()) {
                System.out.print("first()       -> ");
                show(rs);
            }
            if (rs.last()) {
                System.out.print("last()        -> ");
                show(rs);
                System.out.println("Total records : " + rs.getRow());
            }
            if (rs.absolute(2)) {
                System.out.print("absolute(2)   -> ");
                show(rs);
            }
            if (rs.relative(-1)) {
                System.out.print("relative(-1)  -> ");
                show(rs);
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static void show(ResultSet rs) throws SQLException {
        System.out.printf("Roll No: %d | Name: %s | Branch: %s | Marks: %.2f%n",
                rs.getInt("roll_no"),
                rs.getString("name"),
                rs.getString("branch"),
                rs.getDouble("marks"));
    }
}