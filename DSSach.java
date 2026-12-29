import java.util.ArrayList;
import java.io.*;
public class DSSach {
    private ArrayList<Sach> dsSach = new ArrayList<>();
    public void themSach(Sach sach) throws Exception {
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new Exception("Ma sach da ton tai!");
            }
        }
        dsSach.add(sach);
        System.out.println("Them sach thanh cong!");
    }
    public Sach timSach(String maSach) throws Exception {
        for (Sach s : dsSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new Exception("Khong tim thay sach!");
    }
    public void suaSach(String maSach, String tenSach, String nhaXuatBan,
                        int namXuatBan, double donGia, int soLuong)
                        throws Exception {
        Sach s = timSach(maSach);

        s.setTenSach(tenSach);
        s.setNhaXuatBan(nhaXuatBan);
        s.setNamXuatBan(namXuatBan);
        s.setDonGia(donGia);
        s.setSoLuong(soLuong);

        System.out.println("Sua sach thanh cong!");
    }
    public void xoaSach(String maSach) throws Exception {
        Sach s = timSach(maSach);
        dsSach.remove(s);
        System.out.println("Xoa sach thanh cong!");
    }
    public void hienThi() {
        if (dsSach.isEmpty()) {
            System.out.println("Danh sach sach dang rong!");
            return;
        }
        for (Sach s : dsSach) {
            System.out.println(s);
        }
    }
    public void thongKe() {
        double tongGiaoKhoa = 0;
        double tongThamKhao = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa) {
                tongGiaoKhoa += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongThamKhao += s.tinhThanhTien();
            }
        }
        System.out.println("Tong tien sach giao khoa: " + tongGiaoKhoa);
        System.out.println("Tong tien sach tham khao: " + tongThamKhao);
        System.out.println("Tong tien tat ca sach: "
                + (tongGiaoKhoa + tongThamKhao));
    }
    public void trungBinhDonGia() {
        double tong = 0;
        int dem = 0;

        for (Sach s : dsSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            System.out.println("Chua co sach tham khao!");
        } else {
            System.out.println("Trung binh don gia sach tham khao: "
                    + tong / dem);
        }
    }
    public void xuatTheoNXB(String nhaXuatBan) {
        boolean timThay = false;

        for (Sach s : dsSach) {
            if (s instanceof SachGiaoKhoa
                    && s.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB nay!");
        }
    }
    public void ghiFile() throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter("SACH.TXT"));

        for (Sach s : dsSach) {
            String loai;

            if (s instanceof SachGiaoKhoa) {
                loai = "SGK";
            } else {
                loai = "STK";
            }
            bw.write(loai + ";"
                    + s.getMaSach() + ";"
                    + s.getTenSach() + ";"
                    + s.getNhaXuatBan() + ";"
                    + s.getNamXuatBan() + ";"
                    + s.getDonGia() + ";"
                    + s.getSoLuong());
            bw.newLine();
        }
        bw.close();
        System.out.println("Ghi file thanh cong!");
    }
    public void docFile() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader("SACH.TXT"));
        ArrayList<Sach> dsMoi = new ArrayList<>();
        String dong;
        while ((dong = br.readLine()) != null) {
            String[] a = dong.split(";", -1);
            if (a.length != 7) {
                br.close();
                throw new Exception("Du lieu trong file khong hop le!");
            }
            String ma = a[1];
            String ten = a[2];
            String nxb = a[3];
            int nam = Integer.parseInt(a[4]);
            double gia = Double.parseDouble(a[5]);
            int sl = Integer.parseInt(a[6]);
            Sach s;
            if (a[0].equals("SGK")) {
                s = new SachGiaoKhoa(ma, ten, nxb, nam, gia, sl);
            } else if (a[0].equals("STK")) {
                s = new SachThamKhao(ma, ten, nxb, nam, gia, sl);
            } else {
                br.close();
                throw new Exception("Loai sach trong file khong hop le!");
            }
            for (Sach sach : dsMoi) {
                if (sach.getMaSach().equalsIgnoreCase(ma)) {
                    br.close();
                    throw new Exception("Ma sach bi trung trong file!");
                }
            }
            dsMoi.add(s);
        }
        br.close();
        dsSach = dsMoi;

        System.out.println("Doc file thanh cong!");
    }
}
