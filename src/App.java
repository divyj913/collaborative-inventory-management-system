import java.sql.*;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/"; // no DB name yet
        String user = "root";
        String password = "divyjain"; // replace with your MySQL root password

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to MySQL server
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to MySQL successfully!");

            // Create database named 'project'
            String sql = "CREATE DATABASE IF NOT EXISTS project";
            Statement stmt = con.createStatement();
            stmt.executeUpdate(sql);
            System.out.println("🎉 Database 'project' created (or already exists).");

            // Close connection
            stmt.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}