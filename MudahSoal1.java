import java.util.Scanner;

public class MudahSoal1{
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan berat paket");
        int berat = in.nextInt();
        System.out.println("Masukkan jarak tempuh dalam meter");
        int jarak = in.nextInt();
        int biayajarak = 0;
        if (jarak<= 10000){
            biayajarak = 4250;
            System.out.println("Biaya pengiriman:"+ biayajarak + "/kg");
        }else if (jarak> 10000){
            biayajarak = 6000;
            System.out.println("Biaya pengiriman:"+ biayajarak + "/kg");
        }
        
        System.out.println("Masukkan panjang paket");
        int panjang = in.nextInt();
        System.out.println("Masukkan lebar paket");
        int lebar = in.nextInt();
        System.out.println("Masukkan tinggi paket");
        int tinggi = in.nextInt();
        int volume = panjang * lebar * tinggi;
        
        System.out.println("Volume paket kamu: " + volume + "cm^3");
        int biayavolume = 0;
        if (volume < 100){
            biayavolume = 0;
            System.out.println("Tambahan biaya volume barang: Rp " + biayavolume);
        }else {
            biayavolume = 50000;
            System.out.println("Tambahan biaya volume barang: Rp " + biayavolume);
        }

        int totalBiaya = (biayajarak * berat) + biayavolume;
        System.out.println("Total biaya pengiriman: Rp " + totalBiaya);

        in.close();

    }
}