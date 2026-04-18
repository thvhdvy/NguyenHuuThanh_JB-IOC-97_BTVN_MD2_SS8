package xuatsac02_quanlysanpham;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Product[] dssp = new Product[100];
        int sl = 0;
        boolean tiepTuc =  true;
        int choice;
        while(tiepTuc){
            System.out.println("===== MENU SẢN PHẨM =====");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. In danh sách sản phẩm");
            System.out.println("3. Tìm sản phẩm theo khoảng giá");
            System.out.println("4. Thống kê số sản phẩm đã tạo");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = input.nextInt();

            switch(choice){
                case 0:
                    tiepTuc = false;
                    System.out.println("Kết thúc chương trình.");
                    break;
                case 1:
                    System.out.println("Nhập thông tin sản phẩm: ");
                    Product sp = new Product();
                    sp.input();
                    dssp[sl] = sp;
                    sl++;
                    System.out.println("Đã thêm sản phẩm vào danh sách!");
                    break;
                case 2:
                    System.out.println("Danh sách sản phẩm: ");
                    for(int i = 0; i < sl; i++){
                        dssp[i].print();
                    }
                    break;
                case 3:
                    System.out.println("Nhập khoản giá: ");
                    System.out.print("Từ: ");
                    double from = input.nextDouble();
                    System.out.print("Đến: ");
                    double to = input.nextDouble();
                    System.out.printf("Danh sách sản phẩm từ %.2f đến %.2f \n", from, to);
                    for (int i = 0; i < sl; i++){
                        if(dssp[i].getPrice() >= from && dssp[i].getPrice() <= to){
                            dssp[i].print();
                        }
                    }

                    break;
                case 4:
                    System.out.println("Tổng số sản phẩm đã tạo: " + sl);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
                    break;
            }
        }
    }
}
