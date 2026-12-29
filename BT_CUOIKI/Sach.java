public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private double donGia;
    private int soLuong;
    private int namXuatBan;
    private String nhaXuatBan;

    public Sach() {
    }
    public Sach(String maSach, String tenSach, double donGia, int soLuong, int namXuatBan, String nhaXuatBan) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNamXuatBan(namXuatBan);
        this.nhaXuatBan = nhaXuatBan;
    }
    public String getMaSach() {
        return maSach;
    }
    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }
    public String getTenSach() {
        return tenSach;
    }
    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }
    public double getDonGia() {
        return donGia;
    }
    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am.");
        }
        this.donGia = donGia;
    }
    public int getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0.");
        }
        this.soLuong = soLuong;
    }
    public int getNamXuatBan() {
        return namXuatBan;
    }
    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan < 1900 || namXuatBan > 2026) {
            throw new IllegalArgumentException("Nam xuat ban khong hop le.");
        }
        this.namXuatBan = namXuatBan;
    }
    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }
    public abstract String toFileString();
    @Override
    public String toString() {
        return "Ma: " + maSach
                + " | Ten: " + tenSach
                + " | Don gia: " + donGia
                + " | SL: " + soLuong
                + " | Nam XB: " + namXuatBan
                + " | NXB: " + nhaXuatBan
                + " | Thanh tien: " + tinhThanhTien();
    }
}