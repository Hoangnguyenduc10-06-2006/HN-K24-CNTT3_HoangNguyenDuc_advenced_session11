package btvnss11.session11_01;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        Statement statement =null;
        // câu lệnh sql
        String sql =null;

        // tao đối stament
        try(Connection connection =OpenConnection.openConnection()) {
            statement =connection.createStatement();
            statement.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        System.out.println(" thực hiện thành công");
    }
}
