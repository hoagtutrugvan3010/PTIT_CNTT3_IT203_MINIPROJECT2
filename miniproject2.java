import java.util.Scanner;
import java.util.regex.Pattern;

public class QuanLySinhVien {
    private static final String REGEX_MSSV = "^B\\d{7}$"; // B và 7 chữ số

    public static void main(String[] args) {
        String[] danhSachMSSV = new String[100];
        int soLuong = 0;
        Scanner sc = new Scanner(System.in);
        int luaChon;

        do {
            System.out.println("\n========= MENU QUAN LY DIEM SINH VIEN =========");
            System.out.println("1. NHAP DANH SACH SINH VIEN");
            System.out.println("2. HIEN THI DANH SACH SINH VIEN");
            System.out.println("3. TIM KIEM SINH VIEN THEO HOC LUC");
            System.out.println("4. SAP XEP THEO HOC LUC GIAM DAN");
            System.out.println("5. Thoat");
            System.out.print("Lua chon: ");
            luaChon = sc.nextInt();
            sc.nextLine();

            switch (luachon) {
                case 1:
                    public static void main(String[] args) {
                    Scanner sc = new Scanner(System.in);
                    System.out.print("nhap ID sinh vien: ");
                    String idSinhvien = sc.nextLine();

                    System.out.print("nhap ten sinh vien: ");
                    String fullName = sc.nextLine();

                    System.out.print("nhap diem trung binh: ");
                    String score = sc.nextLine();
                    idSinhvien = idsinhvienn(id);
                    fullName = fullnamee(name);
                    score = scoree(score);
                    System.out.println(id + name + score);

                    sc.close();
                break;
                    case 2:
                        System.out.println(id + name + score);

                        sc.close();
                        break;
            }
        }
    }