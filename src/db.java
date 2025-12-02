

import java.awt.Component;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class db {
   Connection conn = null;

   public static Connection java_db() {
      try {
         Class.forName("org.sqlite.JDBC");
         Connection conn = DriverManager.getConnection("jdbc:sqlite:X:\\Recipe_System\\Database\\Recipe_System_DB.db");
         return conn;
      } catch (Exception var1) {
         JOptionPane.showMessageDialog((Component)null, var1);
         return null;
      }
   }
}
