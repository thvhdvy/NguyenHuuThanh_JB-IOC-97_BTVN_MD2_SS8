package xuatsac01_quanlysinhvien;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Student[] dssv = new Student[100];
        boolean tiepTuc =  true;
        int choice;
        while(tiepTuc){
            System.out.println("===== MENU SINH VIÊN =====");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. In danh sách sinh viên");
            System.out.println("3. Tìm sinh viên GPA cao nhất");
            System.out.println("4. In tổng số sinh viên đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = input.nextInt();

            switch(choice){
                case 0:
                    tiepTuc = false;
                    System.out.println("Kết thúc chương trình.");
                    break;
                case 1:
                    System.out.println("Nhập thông tin sinh viên: ");
                    Student student = new Student();
                    student.input();
                    dssv[Student.countStudent - 1] = student;
                    System.out.println("Đã thêm sinh viên vào danh sách!");
                    break;
                case 2:
                    System.out.println("Danh sách sinh viên: ");
                    for(int i = 0; i < Student.countStudent; i++){
                        dssv[i].print();
                    }
                    break;
                case 3:
                    int index = 0;
                    double maxGPA = dssv[0].getGpa();
                    for(int i = 1; i < Student.countStudent; i++){
                        if(dssv[i].getGpa() > maxGPA){
                            maxGPA = dssv[i].getGpa();
                            index = i;
                        }
                    }
                    System.out.println("ID sinh viên điểm GPA cao nhất: " + dssv[index].id + ", GPA: " + dssv[index].gpa);
                    break;
                case 4:
                    System.out.println("Tổng số sinh viên đã tạo: " + Student.getTotalStudent());
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        }
    }
}
