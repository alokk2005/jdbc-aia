import java.sql.*;
public class MyMain {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/aia"; // Database name
        String user = "root";                           // MySQL username
        String password = "0124";                      // MySQL password

        try
        {
            // 1️⃣ Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 2️⃣ Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);

            // 3️⃣ Execute a query
            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery("select * FROM student");

            // 4️⃣ Process the result set
            while (rs.next()) {
                System.out.println(rs.getString("name")+ rs.getString("address")+
                        rs.getString("mobile"));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}