package  BTTUAN9;
import java.util.Scanner;
public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa() {
        super("", "", 0, 0, "");
    }
    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang sach (moi / cu): ");
        tinhTrang = sc.nextLine();
    }
    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong * donGia;
        } else {
            return soLuong * donGia * 0.5;
        }
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Tinh trang: %s | Thanh tien: %.2f\n", tinhTrang, tinhThanhTien());
    }
}