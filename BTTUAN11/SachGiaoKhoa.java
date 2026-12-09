public class SachGiaoKhoa extends Sach {
    private String tinhTrang;
    private double thue;

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, donGia, soLuong);
        this.tinhTrang = tinhTrang;
        this.thue = 0;
        tinhThanhTien();
    }

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang, double thue) {
        super(maSach, tenSach, donGia, soLuong);
        this.tinhTrang = tinhTrang;
        this.thue = thue;
        tinhThanhTien();
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        double tien;
        if ("cu".equalsIgnoreCase(tinhTrang)) {
            tien = getSoLuong() * getDonGia() * 0.5 + thue;
        } else {
            tien = getSoLuong() * getDonGia() + thue;
        }
        setThanhTien(tien);
        return tien;
    }

    @Override
    public String toString() {
        return "SachGiaoKhoa[" + super.toString() + ", tinhTrang=" + tinhTrang + ", thue=" + thue + "]";
    }
}