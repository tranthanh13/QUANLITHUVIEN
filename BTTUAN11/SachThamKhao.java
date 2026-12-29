public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.thue = thue;
        tinhThanhTien();
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia() + thue;
        setThanhTien(tien);
        return tien;
    }

    @Override
    public String toString() {
        return "SachThamKhao[" + super.toString() + ", thue=" + thue + "]";
    }
}