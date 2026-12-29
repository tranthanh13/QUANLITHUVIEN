public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, donGia, soLuong);
        this.tinhTrang = tinhTrang;
        tinhThanhTien();
    }
    public String getTinhTrang() {
        return tinhTrang;
    }
    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }
    @Override
public double tinhThanhTien() {
    double tien;
    if ("cu".equalsIgnoreCase(tinhTrang)) {
        tien = getSoLuong() * getDonGia() * 0.5;
    } else {
        tien = getSoLuong() * getDonGia();
    }
    setThanhTien(tien);
    return tien;
}
    @Override
    public String toString() {
        return "SachGiaoKhoa[" + super.toString() + ", tinhTrang=" + tinhTrang + "]";
    }
}