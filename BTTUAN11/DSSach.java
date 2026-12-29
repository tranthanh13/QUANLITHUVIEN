import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> dsSach;

    public DSSach() {
        dsSach = new ArrayList<>();
    }
    public void themSach(Sach s) {
        if (s != null) {
            s.tinhThanhTien();
            dsSach.add(s);
        }
    }
    public void themSach(String maSach, String tenSach, double donGia, int soLuong, double thue) {
        SachThamKhao stk = new SachThamKhao(maSach, tenSach, donGia, soLuong, thue);
        stk.tinhThanhTien();
        dsSach.add(stk);
    }
    public void themSach(String maSach, String tenSach, double donGia, int soLuong, String tinhTrang) {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, tenSach, donGia, soLuong, tinhTrang);
        sgk.tinhThanhTien();
        dsSach.add(sgk);
    }

    public double tinhTongTien() {
        double tongTien = 0;
        for (Sach s : dsSach) {
            tongTien += s.tinhThanhTien();
        }
        return tongTien;
    }

    public void hienThiDanhSach() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }
}