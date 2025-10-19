
import java.util.Scanner;

public class menghitungPembelanjaan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nama: ");
        String nama = input.nextLine();

        System.out.print("Total Belanja: ");
        double totalBelanja = input.nextDouble();

        System.out.print("Diskon (%): ");
        double diskon = input.nextDouble();

        double potongan = (diskon / 100) * totalBelanja;
        double totalBayar = totalBelanja - potongan;

        System.out.print("Uang Bayar: ");
        double bayar = input.nextDouble();

        double kembalian = bayar - totalBayar;

        System.out.println("Struck Pembelanjaan");
        System.out.println("Nama Pembeli   : " + nama);
        System.out.println("Total Belanja  : Rp" + totalBelanja);
        System.out.println("Diskon         : " + diskon + "%");
        System.out.println("Total Bayar    : Rp" + totalBayar);
        System.out.println("Bayar          : Rp" + bayar);
        System.out.println("Kembalian      : Rp" + kembalian);
    }
}
