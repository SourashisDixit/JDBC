package jdbcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Update2 {

	public static void main(String[] args) throws Exception {
	Class.forName("org.postgresql.Driver");
	
Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","2003");
Statement st=con.createStatement();
Statement st2=con.createStatement();
ResultSet rs=st.executeQuery("select * from student order by regdno");
while(rs.next()) {
	int ro=rs.getInt(1);
	String na=rs.getString(2);
	String br=rs.getString(3);
	int  se=rs.getInt(4);
	long ph=rs.getLong(5);
	String ad=rs.getString(6);
	
	System.out.println(ro+"\t"+na+"\t"+br+"\t"+se+"\t"+ph+"\t"+ad);
	
if(se==4) {
	String qry="update student set sem="+(se+1)+" where regdno="+ro;
	System.out.println(qry);
	int z=st2.executeUpdate(qry);
	if(z>0) {
		System.out.println("Data Update Sucessfully");
	}
}
con.close();
	
}

	}

}
