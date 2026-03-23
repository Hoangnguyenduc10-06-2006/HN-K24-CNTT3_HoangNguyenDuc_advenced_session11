package btvnss11.session11_02;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args)  {

        String sql ="select * from thuoc";

        try(Connection connection = DatabaseConnection.openConnection()){
            Statement statement =connection.createStatement() ;
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                System.out.println("ten_thuoc" + resultSet.getString("ten_thuoc"));
                System.out.println("so_luong_ton" + resultSet.getInt("so_luong_ton"));
            }
        }catch (SQLException e ){
            throw new RuntimeException(e);
        }

    }
}
