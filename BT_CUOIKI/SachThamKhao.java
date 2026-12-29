public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }
    public SachThamKhao(String maSach, String tenSach, double donGia, int soLuong,
                        int namXuatBan, String nhaXuatBan, double thue) {
        super(maSach, tenSach, donGia, soLuong, namXuatBan, nhaXuatBan);
        setThue(thue);
    }
    public double getThue() {
        return thue;
    }
    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am.");
        }
        this.thue = thue;
    }
    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }
    @Override
    public String toFileString() {
        return "STK|" + getMaSach() + "|" + getTenSach() + "|"
                + getDonGia() + "|" + getSoLuong() + "|"
                + getNamXuatBan() + "|" + getNhaXuatBan() + "|" + thue;
    }
    @Override
    public String toString() {
        return "[STK] " + super.toString() + " | Thue: " + thue;
    }
}