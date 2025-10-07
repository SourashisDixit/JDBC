package jdbcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Update3 {
public static void main(String args[]) throws Exception {
	Scanner sc=new Scanner(System.in);
	Class.forName("org.postgresql.Driver");
	 Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","2003");
	 Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,      
			 ResultSet.CONCUR_UPDATABLE);
	 ResultSet rs=st.executeQuery("select * from student order by regdno");
	 while(rs.next()) {
		 int ro=rs.getInt(1);
		 String na=rs.getString(2);
		 String br=rs.getString(3);
		 int se=rs.getInt(4);
		 long ph=rs.getLong(5);
		 String ad= rs.getString(6);
		 System.out.println(ro+"\t"+na+"\t"+br+"\t"+se+"\t"+ph+"\t"+ad);
		 if(ro==104) {
			 System.out.println("Enter new Semester of" + na);
			 String newName=sc.next();
			 rs.updateInt("sem", 5);
			 
			 System.out.println("Enter new address of "+na); 
	          rs.updateString("address", newName); 
	          rs.updateRow(); 
	          System.out.println("Data Updated Successfully"); 
		 }
	 }
	 sc.close();
	 con.close();
	
}
}
