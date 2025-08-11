
package bank.management.system.pkg1;

import java.sql.*;

public class conn {
    
    Connection c;
    Statement s;
    
    public conn() {
        try {
            c = DriverManager.getConnection("jdbc:mysql:///amitdb", "root","PHW#84#jeor");
            s = c.createStatement();
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    
}
