
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class Connect {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        //1.load MySql Driver.
        Class.forName("com.mysql.cj.jdbc.Driver");
        // 2.create Connection
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/tnp",
                "root",
                "sohan@2006"
        );
        //3.create a statement.
        Statement stmt = con.createStatement();

        //create a table
        String sql = "create table empl ("
                + "eno int primary key,"
                + "ename varchar(30),"
                + "esal double"
                + ")";
        stmt.executeUpdate(sql);
        System.out.println("success");

        // 5.close connection.
        con.close();


    }

}
