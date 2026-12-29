import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n==================== QUAN LY THU VIEN ====================");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Sua thong tin sach theo ma");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke tong tien va trung binh don gia sach tham khao");
            System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
            System.out.println("9. Ghi du lieu ra file SACH.TXT");
            System.out.println("10. Doc du lieu tu file SACH.TXT");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("============================================================");
            System.out.print("Nhap lua chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
                switch (chon) {
                    case 1 -> {
                        System.out.print("Ma sach: ");
                        String ma = sc.nextLine();
                        System.out.print("Ten sach: ");
                        String ten = sc.nextLine();
                        System.out.print("Don gia: ");
                        double gia = Double.parseDouble(sc.nextLine());
                        System.out.print("So luong: ");
                        int sl = Integer.parseInt(sc.nextLine());
                        System.out.print("Nam xuat ban: ");
                        int nam = Integer.parseInt(sc.nextLine());
                        System.out.print("Nha xuat ban: ");
                        String nxb = sc.nextLine();
                        System.out.print("Tinh trang (Moi/Cu): ");
                        String tt = sc.nextLine();
                        ql.themSach(new SachGiaoKhoa(ma, ten, gia, sl, nam, nxb, tt));
                    }
                    case 2 -> {
                        System.out.print("Ma sach: ");
                        String ma = sc.nextLine();
                        System.out.print("Ten sach: ");
                        String ten = sc.nextLine();
                        System.out.print("Don gia: ");
                        double gia = Double.parseDouble(sc.nextLine());
                        System.out.print("So luong: ");
                        int sl = Integer.parseInt(sc.nextLine());
                        System.out.print("Nam xuat ban: ");
                        int nam = Integer.parseInt(sc.nextLine());
                        System.out.print("Nha xuat ban: ");
                        String nxb = sc.nextLine();
                        System.out.print("Thue: ");
                        double thue = Double.parseDouble(sc.nextLine());
                        ql.themSach(new SachThamKhao(ma, ten, gia, sl, nam, nxb, thue));
                    }
                    case 3 -> ql.hienThi();
                    case 4 -> {
                        System.out.print("Nhap ma sach can tim: ");
                        Sach s = ql.timKiem(sc.nextLine().trim());
                        System.out.println(s != null ? s : "Khong tim thay sach.");
                    }
                    case 5 -> {
                        System.out.print("Nhap ma sach can sua: ");
                        String ma = sc.nextLine().trim();
                        System.out.print("Ten sach moi: ");
                        String ten = sc.nextLine();
                        System.out.print("Don gia moi: ");
                        double gia = Double.parseDouble(sc.nextLine());
                        System.out.print("So luong moi: ");
                        int sl = Integer.parseInt(sc.nextLine());
                        System.out.print("Nam xuat ban moi: ");
                        int nam = Integer.parseInt(sc.nextLine());
                        ql.suaSach(ma, ten, gia, sl, nam);
                    }
                    case 6 -> {
                        System.out.print("Nhap ma sach can xoa: ");
                        ql.xoaSach(sc.nextLine().trim());
                    }
                    case 7 -> {
                        System.out.println("Tong tien sach giao khoa: " + ql.tongTienSGK());
                        System.out.println("Tong tien sach tham khao: " + ql.tongTienSTK());
                        System.out.println("Tong tien tat ca sach: " + ql.tongTienTatCa());
                        System.out.println("Trung binh don gia sach tham khao: " + ql.trungBinhDonGiaSTK());
                    }
                    case 8 -> {
                        System.out.print("Nhap nha xuat ban: ");
                        ql.xuatSGKTheoNXB(sc.nextLine().trim());
                    }
                    case 9 -> ql.ghiFile(FILE_NAME);
                    case 10 -> ql.docFile(FILE_NAME);
                    case 0 -> System.out.println("Thoat chuong trinh.");
                    default -> System.out.println("Lua chon khong hop le.");
                }
            } catch (IllegalArgumentException | IOException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}