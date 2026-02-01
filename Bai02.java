package Session06;

public class Bai02 {
    static class Account {
        private String username;
        private String password;
        private String email;
        public Account(String username, String password, String email) {
            this.username = username;
            this.password = password;
            this.email = email;
        }
        public void doiMatKhau(String matKhauMoi) {
            this.password = matKhauMoi;
            System.out.println("Đổi mật khẩu thành công!");
        }
        public void hienThiThongTin() {
            System.out.println("Username: " + username);
            System.out.println("Email: " + email);
            System.out.println("Password: ******");
        }
    }
    public static void main(String[] args) {
        Account acc1 = new Account("duymanh", "123456", "duymanh@gmail.com");
        acc1.hienThiThongTin();
        acc1.doiMatKhau("abc@2026");
        acc1.hienThiThongTin();
    }
}
