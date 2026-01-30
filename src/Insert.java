
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;



public class Insert {

    public static void main(String[] args) {
        // TODO Auto-generated method stub

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/tnp",
                    "root",
                    "sohan@2006"
            );
            PreparedStatement pstmt = con.prepareStatement(
                    "insert into empl values(?,?,?)"
            );
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            while(true)
            {
                System.out.println("enter emp id");
                int eno = Integer.parseInt(br.readLine());


                System.out.println("enter emp name");
                String ename = br.readLine();

                System.out.println("enter emp sal");
                double esal = Double.parseDouble(br.readLine());


                // set element into preparedststemrent.here 1,2,3 for which column.
                pstmt.setInt(1,eno );
                pstmt.setString(2,ename);
                pstmt.setDouble(3, esal);

                int count = pstmt.executeUpdate();
                System.out.println(count+"record submmited");

                // ask wheather to continue.
                System.out.println("Do you e=want to continue (yes/no)");
                String choice=br.readLine();

                if(choice.equalsIgnoreCase("no"))
                {
                    break;
                }
            }
            con.close();
            System.out.println("success");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }

}
