package btvnss11.session11_02;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // do trong if chỉ chạy một lần điều kiện nếu không thông qua vòng lặp nếu sau khi đã trả về một bản ghi thì vị trí trước đầu tieen vẫn đang ở bản ghi đầu tiên
    // mã nguồn sau khi sửa đổi để duyệt

    private static final  String DRIVER ="com.mysql.cj.jdbc.Driver";
    private static final  String URL ="jdbc:mysql://localhost:3306/JDBS_JAVA_ADVANCED_SESSION11_01?createDatabaseIfNotExist=true";
    private static final  String USERNAME ="root";
    private static final  String PASSWORD ="Hoangduc2006";

    public static Connection openConnection(){
        Connection connection ;
        try {
            Class.forName(DRIVER);

            connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);

        } catch (ClassNotFoundException |SQLException e) {
            throw new RuntimeException(e);
        }
        return connection ;
    }
}
