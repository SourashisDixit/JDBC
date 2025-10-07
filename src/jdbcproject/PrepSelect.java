package jdbcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PrepSelect {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("org.postgresql.Driver");  

		Connection con=DriverManager.getConnection("jdbc:postgresql://localhost:5432/college","postgres","2003");
		PreparedStatement pst=con.prepareStatement("select * from student where sem=?");
		pst.setInt(1,5);
		ResultSet rs=pst.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getInt(4)+"\t"+rs.getLong(5)+"\t"+rs.getString(6));
			con.close();
		}
				
	}

}
