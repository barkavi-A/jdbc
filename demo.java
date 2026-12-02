import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class demo {
  public static void main(String[] args)throws Exception {
    String sql = "select name from student_table where reg_no = 3";
  String url = "jdbc:mysql://localhost:3306/college";
  String username = "root";
  String pas = "Kavi@0007";

  Connection con =  DriverManager.getConnection(url, username,pas);
  Statement st = con.createStatement();
  ResultSet rs = st.executeQuery(sql);
  if(rs.next()){
  String name =rs.getString(1);
  System.out.println(name);
  }
  else System.out.println("no data");

  con.close();
   st.close();
  rs.close();

// to compile javac -cp ".;lib\*" demo.java
// to run java -cp ".;lib\*" demo 
/*
Part	Meaning
javac	Compile Java program
-cp	Specify classpath
.	Current folder
;	Separates classpath locations in Windows
lib\*	Include all JAR files inside lib
 */
    
  }

}
