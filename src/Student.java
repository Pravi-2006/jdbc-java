//1. Import the Package
import java.sql.*;
public class Student {
    public static void main(String args[])throws SQLException{
        //2.load and Register the dRive
        //class.forName("com.mysql.cj.jdbc.Driver");
        //3.Establish the Connection
        String url="jdbc:mysql://localhost:3306/Student1";
        String user_name = "root";
        String password = "Pravi@2006";
        Connection con = DriverManager.getConnection(url,user_name,password);
        System.out.println("My Sql Is Connected Successfully");
        //4. Statement
        // 5.Execute the sqlQuery(Statement,PreparedStatement)
        // create a Table
        int roll_no=2;
        String Team_name="turtles";
        String sql = "insert into seminar values(?,?)";
        PreparedStatement st = con.prepareStatement(sql);
        st.setInt(1,roll_no);
        st.setString(2,Team_name);
        //6. Process the result(Using the ResultSet)
        // ResultSet rs= st.executeQuery(sql);
        //while(rs.next()) {
        //  System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3));
        // }
        int ans = st.executeUpdate();
        System.out.println(ans+ " row's Affected");
        //7.Close the Connection
       con.close();
    }
}