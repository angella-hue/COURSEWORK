import java.sql.*;
import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;

public class DatabaseHelper {
    private static final String DB_PATH = "FirstBank.accdb";

    public static Connection connect() throws SQLException {
        try {
   File[] jars = {
    new File("Lib/ucanaccess-5.0.1.jar"),
    new File("Lib/commons-lang3-3.8.1.jar"),
    new File("Lib/commons-logging-1.2.jar"),
    new File("Lib/hsqldb-2.7.1.jar"),
    new File("Lib/jackcess-4.0.5.jar")
};
            URL[] urls = new URL[jars.length];
            for (int i = 0; i < jars.length; i++) urls[i] = jars[i].toURI().toURL();
            
            URLClassLoader loader = new URLClassLoader(urls, ClassLoader.getSystemClassLoader());
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver", true, loader);
            
            return DriverManager.getConnection("jdbc:ucanaccess://" + DB_PATH);
        } catch (Exception e) {
            throw new SQLException("Driver load failed: " + e.getMessage());
        }
    }



    public static void insertAccount(String accountNo, String firstName, String lastName, String nin,
                                     String email, String phone, String dob, String accountType,
                                     String branch, double deposit) throws SQLException {
        String sql = "INSERT INTO Accounts (AccountNumber, FirstName, LastName, NIN, Email, Phone, DOB, AccountType, Branch, Deposit) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, accountNo);
            ps.setString(2, firstName);
            ps.setString(3, lastName);
            ps.setString(4, nin);
            ps.setString(5, email);
            ps.setString(6, phone);
            ps.setString(7, dob);
            ps.setString(8, accountType);
            ps.setString(9, branch);
            ps.setDouble(10, deposit);
            ps.executeUpdate();
        }
    }
}