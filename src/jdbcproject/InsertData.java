package jdbcproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class InsertData {
    public static void main(String[] args) throws Exception {
        Class.forName("org.postgresql.Driver");
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/college", "postgres", "2003");

        Statement st = con.createStatement();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rollno:");
        int ro = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.println("Enter name:");
        String na = sc.nextLine();

        System.out.println("Enter Branch:");
        String br = sc.nextLine();

        System.out.println("Enter sem:");
        int se = sc.nextInt();

        System.out.println("Enter Phone number:");
        long ph = sc.nextLong();
        sc.nextLine(); // Consume newline

        System.out.println("Enter address:");
        String ad = sc.nextLine();

        // Corrected SQL query string
        String qry = "INSERT INTO student VALUES (" + ro + ", '" + na + "', '" + br + "', " + se + ", " + ph + ", '" + ad + "')";
        System.out.println("Executing query: " + qry);

        int z = st.executeUpdate(qry);
        if (z > 0) {
            System.out.println("Student data inserted successfully!");
        }

        sc.close();
        con.close();
    }
}