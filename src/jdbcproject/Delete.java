package jdbcproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.*;
public class Delete {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
Class.forName("org.postgresql.Driver");
Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","2003");
Statement st=con.createStatement();

System.out.println("Enter Roll number to delete");
int ro=sc.nextInt();
String qry="delete from student where regdno="+ro;
System.out.println(qry);
int z=st.executeUpdate(qry);
if(z>0) {
	System.out.println("Data Delete Sucessfully");
	con.close();
}
		  

	}

}