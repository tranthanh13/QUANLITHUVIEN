public class HinhChuNhat extends HinhHoc {
    private int chieuDai;
    private int chieuRong;
    public HinhChuNhat(String mauSac, int chieuDai, int chieuRong) {
        super(mauSac);
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }
    @Override
    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }
    @Override
    public String toString() {
        return "HinhChuNhat[chieuDai=" + chieuDai + ", chieuRong=" + chieuRong + ", " + super.toString() + "]";
    }
}