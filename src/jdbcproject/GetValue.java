package jdbcproject;
//import java.sql;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
public class GetValue {

	public static void main(String[] args) throws Exception {
		Class.forName("org.postgresql.Driver");
Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/gec","postgres","2003");
Statement st=con.createStatement();
ResultSet  rs = st.executeQuery("select * from student"); 
while(rs.next()) {
	 System.out.println(rs.getInt("regdno") + "\t" +rs.getString("address") + 
			 "\t" +  rs.getString("branch") + "\t" + rs.getString("name")+"\t"+ rs.getLong("phone") 
			 +"\t"+rs.getString("sem"));
	 con.close();
}

	}

}
