package jdbcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.*;
public class PrepInsert {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		Class.forName("org.postgresql.Driver");
		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","2003");
		PreparedStatement pst=con.prepareStatement("insert into department values(?,?,?)");
		 Scanner sc=new Scanner(System.in);
		 
		 System.out.println("enter deptid");
		 int did=sc.nextInt();
		 System.out.println("Enter dept name");
		 String na=sc.next();
		 System.out.println("Enter dept phone number");
		 long ph=sc.nextLong();
		 
		 pst.setInt(1, did);
		 pst.setString(2, na);
		 pst.setLong(3, ph);
		 sc.close();
		 int z=pst.executeUpdate();
		 if(z>0) {
			 System.out.println("Department data inserted  Sucessfully");
			 con.close();
		 }
		 

	}

}
