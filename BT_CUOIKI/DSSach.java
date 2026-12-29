import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DSSach {
    private final List<Sach> danhSach = new ArrayList<>();

    public void themSach(Sach sach) {
        if (sach == null || sach.getMaSach() == null || sach.getMaSach().isBlank()) {
            throw new IllegalArgumentException("Ma sach khong duoc rong.");
        }
        if (timKiem(sach.getMaSach()) != null) {
            throw new IllegalArgumentException("Trung ma sach: " + sach.getMaSach());
        }
        danhSach.add(sach);
    }
    public Sach timKiem(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }
    public void suaSach(String maSach, String tenMoi, double donGiaMoi, int soLuongMoi, int namMoi) {
        Sach s = timKiem(maSach);
        if (s == null) {
            throw new IllegalArgumentException("Khong tim thay sach: " + maSach);
        }
        s.setTenSach(tenMoi);
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
        s.setNamXuatBan(namMoi);
    }
    public void xoaSach(String maSach) {
        Sach s = timKiem(maSach);
        if (s == null) {
            throw new IllegalArgumentException("Khong tim thay sach: " + maSach);
        }
        danhSach.remove(s);
    }
    public void hienThi() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : danhSach) {
            System.out.println(s);
        }
    }
    public double tongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }
    public double tongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }
    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }
    public double trungBinhDonGiaSTK() {
        double tong = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tong / dem;
    }
    public void xuatSGKTheoNXB(String nxb) {
        boolean co = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s);
                co = true;
            }
        }
        if (!co) {
            System.out.println("Khong co sach giao khoa thuoc Nha Xuat Ban: " + nxb);
        }
    }
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }
    public void docFile(String tenFile) throws IOException {
        List<Sach> dsTam = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|");
                if (parts.length < 8) {
                    continue;
                }
                String loai = parts[0].trim();
                String ma = parts[1].trim();
                String ten = parts[2].trim();
                double gia = Double.parseDouble(parts[3].trim());
                int sl = Integer.parseInt(parts[4].trim());
                int nam = Integer.parseInt(parts[5].trim());
                String nxb = parts[6].trim();

                if ("SGK".equalsIgnoreCase(loai)) {
                    dsTam.add(new SachGiaoKhoa(ma, ten, gia, sl, nam, nxb, parts[7].trim()));
                } else if ("STK".equalsIgnoreCase(loai)) {
                    double thue = Double.parseDouble(parts[7].trim());
                    dsTam.add(new SachThamKhao(ma, ten, gia, sl, nam, nxb, thue));
                }
            }
        }
        danhSach.clear();
        danhSach.addAll(dsTam);
    }
}