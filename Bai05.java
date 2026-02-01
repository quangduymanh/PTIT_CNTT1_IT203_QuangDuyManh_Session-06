package Session06;

public class Bai05 {
    static class Book {
        private String maSach;
        private String tenSach;
        private double gia;
        public Book(String maSach, String tenSach, double gia) {
            this.maSach = maSach;
            this.tenSach = tenSach;
            this.gia = gia;
        }
        public void hienThiThongTin() {
            System.out.println("Mã sách: " + maSach);
            System.out.println("Tên sách: " + tenSach);
            System.out.println("Giá: " + gia);
        }
    }
    public static void main(String[] args) {
        Book b1 = new Book("S01", "Lập trình Java cơ bản", 95000);
        Book b2 = new Book("S02", "Cấu trúc dữ liệu", 120000);
        b1.hienThiThongTin();
        b2.hienThiThongTin();
    }
}
