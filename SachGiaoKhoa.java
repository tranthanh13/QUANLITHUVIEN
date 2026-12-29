public class SachGiaoKhoa extends Sach {
    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong) {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, donGia, soLuong);
    }
    @Override
    public double tinhThanhTien() {
        return getDonGia() * getSoLuong();
    }
    @Override
    public String toString() {
        return "SACH GIAO KHOA - " + super.toString()
                + ", Thanh tien: " + tinhThanhTien();
    }
}
