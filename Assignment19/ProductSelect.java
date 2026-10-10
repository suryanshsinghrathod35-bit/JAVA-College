import java.sql.*;

public class ProductSelect {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sit_college";
        String user = "root";
        String password = "SURYANSH#MYSQL4514";   // change this

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database.\n");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(
                "SELECT product_id, product_name, quantity, price FROM product");

            System.out.printf("%-12s %-18s %-10s %-10s%n",
                    "Product ID", "Product Name", "Quantity", "Price");
            System.out.println("-----------------------------------------------------");
            while (rs.next()) {
                System.out.printf("%-12d %-18s %-10d %-10.2f%n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price"));
            }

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