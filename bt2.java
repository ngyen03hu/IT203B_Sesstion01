import java.util.Scanner;

public class bt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tong so nguoi dung: ");
        int tongNguoi = sc.nextInt();
        System.out.print("Nhap so nhom muon chia: ");
        int soNhom = sc.nextInt();

        try {
            int ketQua = tongNguoi / soNhom;
            System.out.println("Moi nhom co " + ketQua + " nguoi");
        } catch (ArithmeticException var5) {
            System.out.println("Khong the chia cho 0!");
        }

        System.out.println("Chuong trinh van tiep tuc chay...");
        sc.close();
    }
}
