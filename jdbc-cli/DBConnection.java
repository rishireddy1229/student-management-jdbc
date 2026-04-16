import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    @SuppressWarnings("UseSpecificCatch")
    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String user = "root";
            String password = "root123"; // use your password

            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println("Error"+e);
            return null;
        }
    }
}