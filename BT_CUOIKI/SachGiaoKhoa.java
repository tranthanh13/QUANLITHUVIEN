public class SachGiaoKhoa extends Sach {
    private String tinhTrang; 

    public SachGiaoKhoa() {
    }
    public SachGiaoKhoa(String maSach, String tenSach, double donGia, int soLuong,
                        int namXuatBan, String nhaXuatBan, String tinhTrang) {
        super(maSach, tenSach, donGia, soLuong, namXuatBan, nhaXuatBan);
        this.tinhTrang = tinhTrang;
    }
    public String getTinhTrang() {
        return tinhTrang;
    }
    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }
    @Override
    public double tinhThanhTien() {
        if ("Cu".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia() * 0.5;
        }
        return getSoLuong() * getDonGia();
    }
    @Override
    public String toFileString() {
        return "SGK|" + getMaSach() + "|" + getTenSach() + "|"
                + getDonGia() + "|" + getSoLuong() + "|"
                + getNamXuatBan() + "|" + getNhaXuatBan() + "|" + tinhTrang;
    }
    @Override
    public String toString() {
        return "[SGK] " + super.toString() + " | Tinh trang: " + tinhTrang;
    }
}