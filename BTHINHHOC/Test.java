public class Test {
    public static void main(String[] args) {
        HinhHoc h1 = new HinhChuNhat("Do", 4, 5);
        System.out.println(h1);
        System.out.println("Dien tich la: " + h1.tinhDienTich());

        HinhHoc h2 = new HinhTamGiac("Xanh", 4, 5);
        System.out.println(h2);
        System.out.println("Dien tich la: " + h2.tinhDienTich());
    }
}