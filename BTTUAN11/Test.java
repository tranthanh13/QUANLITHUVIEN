import java.util.Scanner;
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        int chon;

        do {
            System.out.println("\n===== QUAN LY SACH THU VIEN (TUAN 11) =====");
            System.out.println("1. Them mot doi tuong Sach tao san");
            System.out.println("2. Nhap va them Sach Giao Khoa");
            System.out.println("3. Nhap va them Sach Tham Khao");
            System.out.println("4. Hien thi danh sach sach");
            System.out.println("5. Tinh tong tien tat ca sach");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    Sach sSan = new SachThamKhao("STK01", "Lap trinh Java", 100000, 2, 15000);
                    ql.themSach(sSan);
                    System.out.println("Da them sach tao san.");
                    break;

                case 2:
                    System.out.print("Nhap ma sach: ");
                    String maSGK = sc.nextLine();
                    System.out.print("Nhap ten sach: ");
                    String tenSGK = sc.nextLine();
                    System.out.print("Nhap don gia: ");
                    double giaSGK = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhap so luong: ");
                    int slSGK = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhap tinh trang (moi/cu): ");
                    String ttSGK = sc.nextLine();
                    ql.themSach(maSGK, tenSGK, giaSGK, slSGK, ttSGK);
                    System.out.println("Da them Sach Giao Khoa.");
                    break;

                case 3:
                    System.out.print("Nhap ma sach: ");
                    String maSTK = sc.nextLine();
                    System.out.print("Nhap ten sach: ");
                    String tenSTK = sc.nextLine();
                    System.out.print("Nhap don gia: ");
                    double giaSTK = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhap so luong: ");
                    int slSTK = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhap thue: ");
                    double thueSTK = Double.parseDouble(sc.nextLine());
                    ql.themSach(maSTK, tenSTK, giaSTK, slSTK, thueSTK);
                    System.out.println("Da them Sach Tham Khao.");
                    break;

                case 4:
                    System.out.println("--- Danh sach sach ---");
                    ql.hienThiDanhSach();
                    break;

                case 5:
                    System.out.println("Tong tien tat ca sach: " + ql.tinhTongTien());
                    break;

                case 0:
                    System.out.println("Thoat chuong trinh.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (chon != 0);

        sc.close();
    }
}