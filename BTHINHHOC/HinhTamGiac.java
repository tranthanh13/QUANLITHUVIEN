public class HinhTamGiac extends HinhHoc {
    private int canhDay;
    private int chieuCao;
    public HinhTamGiac(String mauSac, int canhDay, int chieuCao) {
        super(mauSac);
        this.canhDay = canhDay;
        this.chieuCao = chieuCao;
    }
    @Override
    public double tinhDienTich() {
        return 0.5 * canhDay * chieuCao;
    }
    @Override
    public String toString() {
        return "HinhTamGiac[canhDay=" + canhDay + ", chieuCao=" + chieuCao + ", " + super.toString() + "]";
    }
}