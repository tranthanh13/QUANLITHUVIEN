public abstract class HinhHoc {
    private String mauSac;
    public HinhHoc(String mauSac) {
        this.mauSac = mauSac;
    }
    public abstract double tinhDienTich();
    @Override
    public String toString() {
        return "HinhHoc[mauSac=" + mauSac + "]";
    }
}