import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> dsSach;

    public DSSach() {
        dsSach = new ArrayList<>();
    }
    public void themSach(Sach s) {
        if (s != null) {
            dsSach.add(s);
        }
    }
    public boolean xoaTheoMa(String maSach) {
        return dsSach.removeIf(s -> s.getMaSach().equalsIgnoreCase(maSach));
    }
    public boolean capNhatTheoMa(String maSach, String tenSachMoi, double donGiaMoi, int soLuongMoi) {
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                s.setTenSach(tenSachMoi);
                s.setDonGia(donGiaMoi);
                s.setSoLuong(soLuongMoi);
                s.tinhThanhTien();
                return true;
            }
        }
        return false;
    }
    public void thongKeTheoLoai() {
        int soLuongSGK = 0;
        int soLuongSTK = 0;
        double tongTienSGK = 0;
        double tongTienSTK = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                soLuongSGK++;
                tongTienSGK += s.getThanhTien();
            } else if (s instanceof SachThamKhao) {
                soLuongSTK++;
                tongTienSTK += s.getThanhTien();
            }
        }

        System.out.println("Thong ke Sach giao khoa: so dau sach = " + soLuongSGK + ", tong thanh tien = " + tongTienSGK);
        System.out.println("Thong ke Sach tham khao: so dau sach = " + soLuongSTK + ", tong thanh tien = " + tongTienSTK);
    }
    public void hienThiDanhSach() {
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }
}