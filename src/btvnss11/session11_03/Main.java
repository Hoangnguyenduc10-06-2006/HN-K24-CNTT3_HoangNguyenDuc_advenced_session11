package btvnss11.session11_03;

import btvnss11.session11_02.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Statement sẽ trả về số dòng dã bị thay đổi nếu lớn hơn không thì có nghĩa tìm thấy một phần từ và cập nhật thành công
        Scanner scanner= new Scanner(System.in);
        System.out.println("mời banj nhập id giuong bênh cần thay đổi:");
        String input =scanner.nextLine() ;

        String sql = "update GiuongBenh set trang_thai ='Trong' where ma_giuong= ' "+input+" ' ";
        try (Connection connection = DatabaseConnection.openConnection()){
            Statement statement =connection.createStatement();
            int rows = statement.executeUpdate(sql);
            if (rows == 0) {
                System.out.println("Không tìm thấy mã giường!");
            } else {
                System.out.println("Cập nhật thành công!");
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

    }
}
