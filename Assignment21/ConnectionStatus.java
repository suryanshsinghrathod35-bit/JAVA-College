import java.sql.*;

public class ConnectionStatus {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sit_college";
        String user = "root";
        String password = "SURYANSH#MYSQL4514";   

        try {
            // DriverManager: loads driver and creates the connection
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully.");

            // Connection: active session with the database
            Connection con = DriverManager.getConnection(url, user, password);

            if (con != null && !con.isClosed()) {
                System.out.println("Connection Status: CONNECTED");

                DatabaseMetaData meta = con.getMetaData();
                System.out.println("Database Product : " + meta.getDatabaseProductName());
                System.out.println("Database Version : " + meta.getDatabaseProductVersion());
                System.out.println("Driver Name      : " + meta.getDriverName());
                System.out.println("Connected To     : " + con.getCatalog());

                // Statement: executes a static SQL query
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT NOW()");
                if (rs.next()) {
                    System.out.println("Server Time      : " + rs.getString(1));
                }
                rs.close();
                stmt.close();
            }

            con.close();
            System.out.println("Connection closed. Is closed? " + con.isClosed());

        } catch (ClassNotFoundException e) {
            System.out.println("Connection Status: FAILED (driver not found) - " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Connection Status: FAILED - " + e.getMessage());
        }
    }
}