package btvnss11.session11_01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class OpenConnection {
    /*
       trong một hệ thống nếu không đong kết nối sẽ gây hao tổn tài nguyên ,
       kết nối rơi vào trạng thái treo mà treen các thiết bị khác không thể kết nối đến db
       dễ bị tấn công do các hacker có thể tạo các đoạn mã kết nối giả
       rò rỉ dữ liệu các thông tin nhạy cảm thông qua bộ nhớ hoặc buffer
        */

    private final static  String  DRIVER = "com.mysql.cj.jdbc.Driver";
    private final static  String  URL ="jdbc:mysql://localhost:3306/JDBS_JAVA_ADVANCED_SESSION11_01?createDatabaseIfNotExist=true";
    private final static  String  USERNAME ="root";
    private final static  String  PASSWORD ="Hoangduc2006";

    public static Connection openConnection(){
        Connection connection;

        // mở kết nối

        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return  connection;
    }

}
