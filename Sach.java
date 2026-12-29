public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach(String maSach, String tenSach, String nhaXuatBan,
                int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }
    public String getMaSach() {
        return maSach;
    }
    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty())
            throw new IllegalArgumentException("Ma sach khong duoc rong");
        this.maSach = maSach;
    }
    public String getTenSach() {
        return tenSach;
    }
    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty())
            throw new IllegalArgumentException("Ten sach khong duoc rong");
        this.tenSach = tenSach;
    }
    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty())
            throw new IllegalArgumentException("Nha xuat ban khong duoc rong");
        this.nhaXuatBan = nhaXuatBan;
    }
    public int getNamXuatBan() {
        return namXuatBan;
    }
    public void setNamXuatBan(int namXuatBan) {
        if (namXuatBan <= 0)
            throw new IllegalArgumentException("Nam xuat ban khong hop le");
        this.namXuatBan = namXuatBan;
    }
    public double getDonGia() {
        return donGia;
    }
    public void setDonGia(double donGia) {
        if (donGia <= 0)
            throw new IllegalArgumentException("Don gia phai lon hon 0");
        this.donGia = donGia;
    }
    public int getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0)
            throw new IllegalArgumentException("So luong phai lon hon 0");
        this.soLuong = soLuong;
    }
    public abstract double tinhThanhTien();
    public String toString() {
        return "Ma sach: " + maSach
                + ", Ten sach: " + tenSach
                + ", Nha xuat ban: " + nhaXuatBan
                + ", Nam xuat ban: " + namXuatBan
                + ", Don gia: " + donGia
                + ", So luong: " + soLuong;
    }
}
