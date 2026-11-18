package  BTTUAN9;
import java.util.Scanner;

public class SachThamKhao extends Sach {
    private double thue;
    public SachThamKhao() {
        super("", "", 0, 0, "");
    }
    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tien thue: ");
        thue = sc.nextDouble();
        sc.nextLine();
    }
   @Override
public double tinhThanhTien() {
    return (soLuong * donGia) + thue;
}
    public double getDonGia() {
        return donGia;
    }
    @Override
    public void xuat() {
        super.xuat();
        System.out.printf(" | Thue: %.2f | Thanh tien: %.2f\n", thue, tinhThanhTien());
    }
}