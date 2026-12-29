import java.util.Scanner;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static DSSach ds = new DSSach();
    public static String nhapChuoi(String thongBao) {
        System.out.print(thongBao);
        return sc.nextLine();
    }
    public static int nhapSoNguyen(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }
    public static double nhapSoThuc(String thongBao) {
        while (true) {
            try {
                System.out.print(thongBao);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
            }
        }
    }
    public static Sach nhapSach() {
        System.out.println("\n1. Sach giao khoa");
        System.out.println("2. Sach tham khao");

        int loai = nhapSoNguyen("Chon loai sach: ");

        String ma = nhapChuoi("Nhap ma sach: ");
        String ten = nhapChuoi("Nhap ten sach: ");
        String nxb = nhapChuoi("Nhap nha xuat ban: ");
        int nam = nhapSoNguyen("Nhap nam xuat ban: ");
        double gia = nhapSoThuc("Nhap don gia: ");
        int sl = nhapSoNguyen("Nhap so luong: ");
        if (loai == 1) {
            return new SachGiaoKhoa(ma, ten, nxb, nam, gia, sl);
        } else if (loai == 2) {
            return new SachThamKhao(ma, ten, nxb, nam, gia, sl);
        } else {
            throw new IllegalArgumentException("Loai sach khong hop le!");
        }
    }
    public static void hienThiMenu() {
        System.out.println("\n========== QUAN LY THU VIEN ==========");
        System.out.println("1. Them sach");
        System.out.println("2. Sua sach");
        System.out.println("3. Xoa sach");
        System.out.println("4. Tim kiem sach");
        System.out.println("5. Hien thi danh sach sach");
        System.out.println("6. Thong ke tong tien");
        System.out.println("7. Trung binh don gia sach tham khao");
        System.out.println("8. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9. Ghi danh sach vao file");
        System.out.println("10. Doc danh sach tu file");
        System.out.println("0. Thoat");
        System.out.println("======================================");
    }
    public static void main(String[] args) {
        int chon;
        do {
            hienThiMenu();
            chon = nhapSoNguyen("Nhap lua chon: ");
            try {
                switch (chon) {
                    case 1:
                        Sach s = nhapSach();
                        ds.themSach(s);
                        break;
                    case 2:
                        String maSua = nhapChuoi("Nhap ma sach can sua: ");
                        String ten = nhapChuoi("Nhap ten sach moi: ");
                        String nxb = nhapChuoi("Nhap nha xuat ban moi: ");
                        int nam = nhapSoNguyen("Nhap nam xuat ban moi: ");
                        double gia = nhapSoThuc("Nhap don gia moi: ");
                        int sl = nhapSoNguyen("Nhap so luong moi: ");

                        ds.suaSach(maSua, ten, nxb, nam, gia, sl);
                        break;
                    case 3:
                        String maXoa = nhapChuoi("Nhap ma sach can xoa: ");
                        ds.xoaSach(maXoa);
                        break;
                    case 4:
                        String maTim = nhapChuoi("Nhap ma sach can tim: ");
                        System.out.println(ds.timSach(maTim));
                        break;
                    case 5:
                        ds.hienThi();
                        break;
                    case 6:
                        ds.thongKe();
                        break;
                    case 7:
                        ds.trungBinhDonGia();
                        break;
                    case 8:
                        String nxbTim = nhapChuoi("Nhap nha xuat ban: ");
                        ds.xuatTheoNXB(nxbTim);
                        break;
                    case 9:
                        ds.ghiFile();
                        break;
                    case 10:
                        ds.docFile();
                        break;
                    case 0:
                        System.out.println("Ket thuc chuong trinh!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        } while (chon != 0);
    }
}
