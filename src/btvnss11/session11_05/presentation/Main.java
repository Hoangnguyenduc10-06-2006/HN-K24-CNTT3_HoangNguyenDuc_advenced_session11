package btvnss11.session11_05.presentation;

import btvnss11.session11_05.dao.DoctorDAO;
import btvnss11.session11_05.model.Doctor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int choice ;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Xem danh sách bác sĩ");
            System.out.println("2. Thêm bác sĩ");
            System.out.println("3. Thống kê chuyên khoa");
            System.out.println("4. Thoát");
            System.out.println("lựa chọn:");
            choice=Integer.parseInt(sc.nextLine());

            DoctorDAO dao = new DoctorDAO();
            switch (choice){
                case 1:
                    System.out.println("danh sach ba si:");
                    for (Doctor doctor :dao.getListDoctor()){
                        System.out.println("mã bác sĩ: "+doctor.getId());
                        System.out.println("tên bác sĩ: "+doctor.getName());
                        System.out.println("chuyên khoa: "+doctor.getSpecialization());
                    }
                    break;
                case 2:
                    System.out.print("Nhập mã: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập chuyên khoa: ");
                    String spec = sc.nextLine();

                    Doctor d = new Doctor(id, name, spec);
                    dao.addDoctor(d);
                    break;
                case 3:
                    System.out.println("thống kê chuyên ngành:");
                    dao.showSpecialization();
                    break;
                case 4:
                    break;
                default:
                    System.err.println("khng hợp lệ");
            }
        }while (choice !=4);

    }
}
