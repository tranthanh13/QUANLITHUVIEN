public class Test {
    public static void main(String[] args) {
        DSSach ql = new DSSach();

        Sach sgk1 = new SachGiaoKhoa("SGK01", "Toan 10", 20000, 3, "moi");
        Sach sgk2 = new SachGiaoKhoa("SGK02", "Van 11", 18000, 2, "cu");
        Sach stk1 = new SachThamKhao("STK01", "Lap trinh Java", 100000, 2, 10000);

        ql.themSach(sgk1);
        ql.themSach(sgk2);
        ql.themSach(stk1); 

        System.out.println("--- Danh sach sau khi them ---");
        ql.hienThiDanhSach();
        ql.thongKeTheoLoai();

        System.out.println("\n--- Sau khi cap nhat SGK01 ---");
        ql.capNhatTheoMa("SGK01", "Toan 10 Nang cao", 25000, 3);
        ql.hienThiDanhSach();

        System.out.println("\n--- Sau khi xoa SGK02 ---");
        ql.xoaTheoMa("SGK02");
        ql.hienThiDanhSach();
        ql.thongKeTheoLoai();
    }
}