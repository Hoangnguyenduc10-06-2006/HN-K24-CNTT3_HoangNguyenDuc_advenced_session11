package btvnss11.session11_04;

import btvnss11.session11_02.DatabaseConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Main {
    // trong đây điều kiện do hacker sửa đổi bằng or 1 = 1 sẽ luôn true
    // nên khi truy vấn sẽ lấy ra toàn bộ thông tin trong sb ra ngoài

    public static String sanitizeInput(String input) {// thêm phương thức thay toàn bộ dấu bằng khoảng trống bằn replaceAll
        return input.replaceAll("[';--]", "");
    }

    public static void main(String[] args) {
        // Statement sẽ trả về số dòng dã bị thay đổi nếu lớn hơn không thì có nghĩa tìm thấy một phần từ và cập nhật thành công
        Scanner scanner= new Scanner(System.in);
        System.out.println("mời banj nhập tên ệnh nhân muốn hiển thị:");
        String input =scanner.nextLine() ;

        String sql = "SELECT * FROM Patients WHERE name = '" + input + "'";
        try (Connection connection = DatabaseConnection.openConnection()){
            Statement statement =connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);

            while (rs.next()){
                System.out.println("mã: " +rs.getInt("patient_id"));
                System.out.println("tên: " +rs.getString("name"));
                System.out.println("tên: " +rs.getInt("age"));
                System.out.println("giới tính: " +rs.getString("gender"));
                System.out.println("số điện thoại: " +rs.getString("phone"));
                System.out.println("địa chỉ: " +rs.getString("address"));
                System.out.println("thời gian tạo: " +rs.getString("created_at"));
            }

        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

    }
}

