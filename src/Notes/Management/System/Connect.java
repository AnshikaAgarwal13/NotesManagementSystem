
package Notes.management.system;

import java.sql.*;

public class Connect {
    
    Connection co;
    Statement st;
    
    public Connect()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            co = DriverManager.getConnection("jdbc:mysql://localhost:3306/notesmanagementsystem","root","AS39#pss");
            st = co.createStatement();
            
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public static void main(String[] args)
    {
        
    }
}
