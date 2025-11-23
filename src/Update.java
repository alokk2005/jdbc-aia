import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Update {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/aia"; // Database name
        String user = "root";                           // MySQL username
        String password = "0124";                      // MySQL password
        String query = "Update student set name=?,address=? where mobile=?";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name to Update : ");
        String name=sc.next();
        System.out.println("Enter mobile Number : ");
        String mob=sc.next();
        System.out.println("Enter Address to Update : ");
        String addr=sc.next();
        try
        {
            // 1️⃣ Load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 2️⃣ Establish connection
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database successfully!");
            // 3️⃣ Prepare statement for insertion
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setString(1,name);
            pstmt.setString(2,addr);
            pstmt.setString(3,mob);
            int rows=pstmt.executeUpdate();
            if(rows>0)
                System.out.println("Record Updated ");
            else
                System.out.println("Error in Updation");


        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}