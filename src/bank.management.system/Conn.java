package bank.management.system;
import java.sql.*;

public class Conn {

    Connection c;
    Statement s;
    public Conn() {
        try{
            //1.Register the driver (Optional)
            // java picks this line by itself , we don't have to do it explicitly -
            //     Class.forName(com.mysql.cj.jdbc.Driver);

            //2.Create Connection
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root","himanshu#64");

            //3.Create Statement
            s = c.createStatement();

        } catch (Exception e){
            System.out.println(e);
        }
    }
}
