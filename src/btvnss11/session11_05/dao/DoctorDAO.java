package btvnss11.session11_05.dao;

import btvnss11.session11_02.DatabaseConnection;
import btvnss11.session11_05.model.Doctor;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    // lấy danh sach bac six
    public List<Doctor> getListDoctor(){

        List<Doctor> result =new ArrayList<>();

        String sql ="select * from doctors" ;
        try(Connection connection = DatabaseConnection.openConnection()){
            Statement statement =connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()){
                Doctor doctor =new Doctor(resultSet.getInt("id"),resultSet.getString("name"),resultSet.getString("specialization"));
                result.add(doctor);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    // thêm bác sĩ
    public void addDoctor(Doctor doctor){
        String sql ="INSERT into doctors(id,name,specialization) values ('"+doctor.getId()+"','"+doctor.getName()+"','"+doctor.getSpecialization()+"' )";

        try(Connection connection = DatabaseConnection.openConnection()){
            Statement statement =connection.createStatement();
            int resultSet = statement.executeUpdate(sql);

            if (resultSet > 0){
                System.out.println("theem thanh công");
            }else {
                System.err.println("thm ko thành công");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    //thống kê chuyên khoa
    public void showSpecialization(){
        String sql = "SELECT specialization, COUNT(*) as total FROM Doctors GROUP BY specialization";

        try(Connection connection = DatabaseConnection.openConnection()){
            Statement statement =connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()){
            System.out.println("chuyên khoa: "+ resultSet.getString("specialization") + " - tổng số: " +resultSet.getInt("total"));
        }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
