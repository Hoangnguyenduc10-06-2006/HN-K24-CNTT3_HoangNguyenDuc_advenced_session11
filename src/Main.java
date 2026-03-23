import java.sql.Connection;
import java.sql.DriverAction;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    private final static String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static String URL = "jdbc:mysql://localhost:3306/JDBS_JAVA_ADVANCED_SESSION11?createDatabaseIfNotExist=true";
    private final static String USERNAME = "";
    private final static String PASSWORD = "";


    public static Connection openConnection(){
        Connection connection ;
        // mở kết nốt

        try {
            Class.forName(DRIVER);

           connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);


        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return connection ;
    }

    public static void main(String[] args) {

    }
}