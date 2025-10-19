
import java.util.Scanner;

public class HitungBuah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Menghitung Total Buah Ibu Sisca");

        System.out.print("Masukkan jumlah mangga yang dibeli: ");
        int mangga = input.nextInt();

        System.out.print("Masukkan jumlah tetangga: ");
        int tetangga = input.nextInt();

        System.out.print("Masukkan jumlah jambu per tetangga: ");
        int jambuPerTetangga = input.nextInt();

        System.out.print("Masukkan jumlah mangga busuk: ");
        int manggaBusuk = input.nextInt();

        int totalJambu = tetangga * jambuPerTetangga;
        int manggaBaik = mangga - manggaBusuk;
        int totalBuah = totalJambu + manggaBaik;

        System.out.println("Hasil perhitungan");
        System.out.println("Total Jambu Dibeli   : " + totalJambu + " pcs");
        System.out.println("Total Mangga Baik    : " + manggaBaik + " pcs");
        System.out.println("Total Buah Keseluruhan: " + totalBuah + " pcs");
    }
}

            


