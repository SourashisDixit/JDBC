package jdbcproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class Update {
    public static void main(String[] args) throws Exception {
        // Load PostgreSQL Driver
        Class.forName("org.postgresql.Driver");

        // Establish Connection
        Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/college", "postgres", "2003");

        // Prepare Scanner
        Scanner sc = new Scanner(System.in);

        // Take Inputs
        System.out.println("Enter roll number to Update:");
        int ro = sc.nextInt();
        sc.nextLine(); // Consume newline left by nextInt()

        System.out.println("Enter name to be Updated:");
        String na = sc.nextLine();

        System.out.println("Enter Branch to be Updated:");
        String br = sc.nextLine();

        System.out.println("Enter semester to update:");
        int se = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter mobile number to Update:");
        long ph = sc.nextLong();
        sc.nextLine(); 

        System.out.println("Enter address to Update:");
        String ad = sc.nextLine();

        String qry = "UPDATE student SET \"stdname\"='" + na + "', branch='" + br + "', sem=" + se +
                ", phoneno=" + ph + ", \"stdaddress\"='" + ad + "' WHERE regdno=" + ro;


        // Print Query for Debugging
        System.out.println("Executing Query: " + qry);

        // Execute Update Query
        Statement st = con.createStatement();
        int z = st.executeUpdate(qry);

        // Check if Update was Successful
        if (z > 0) {
            System.out.println("Data Updated Successfully!");
        } else {
            System.out.println("No record found with the given roll number.");
        }

        // Close Resources
        st.close();
        con.close();
        sc.close();
    }
}
