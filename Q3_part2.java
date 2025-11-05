import java.sql.*;

public class Q3_part2 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college"; // database URL
        String user = "root"; // MySQL username
        String pass = "password"; // MySQL password

        Connection con = null;
        PreparedStatement pst = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Connection Successful");

            String sql = "INSERT INTO students(name, rollNo) VALUES(?, ?)";
            pst = con.prepareStatement(sql);
            pst.setString(1, "Vivek Shukla"); 
            pst.setInt(2, 101);               

            int rows = pst.executeUpdate();
            if(rows > 0) {
                System.out.println("Record Inserted");
            }

        } catch(ClassNotFoundException e) {
            System.out.println("JDBC Driver not found: " + e);
        } catch(SQLException e) {
            System.out.println("Database error: " + e);
        } finally {
            try {
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch(SQLException e) {
                System.out.println("Error closing resources: " + e);
            }
        }
    }
}
