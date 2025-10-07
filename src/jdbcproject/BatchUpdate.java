package jdbcproject;

import java.sql.*;  
public class BatchUpdate { 
 public static void main(String[] args) throws Exception { 
   Class.forName("org.postgresql.Driver");  
        Connection  con = 
DriverManager.getConnection("jdbc:postgresql://localhost:5432/college", "postgres", 
"2003"); 
        Statement  st = con.createStatement(); 
 
        for(int i=2001, j=65; i<2011; i++, j++) { 
         String qry= "insert into employee values(" + i + ", '" + ((char)j) + "','2002-03-15', 51, 30500)"; 
         System.out.println(qry); 
         st.addBatch(qry); 
        } 
        int z[] = st.executeBatch(); 
        System.out.println("Employee data inserted successfully !!"); 
       con.close();  
 } 
}; 