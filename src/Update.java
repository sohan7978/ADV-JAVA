import java.io.*;
import java.sql.*;
public class Update {
    public static void main (String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/tnp",
                    "root",
                    "sohan@2006");
            String sql ="update empl set esal = ? where eno=?";
            PreparedStatement stmt =con.prepareStatement(sql);
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("enter the eno to change");
            int eid = Integer.parseInt(br.readLine());
            System.out.println("enter the esal to change");
            double esal=Double.parseDouble(br.readLine());
            stmt.setInt(2, eid);
            stmt.setDouble(1, esal);
            int count =stmt.executeUpdate();
            System.out.println(count +"line affected");
            con.close();



        }
        catch(Exception e) {
            System.out.println(e);
        }

    }
}
