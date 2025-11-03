import java.util.Scanner;

public class SoalMudah{
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan berat paket");
        int berat = in.nextInt();
         if (berat % 2 == 0){
            System.out.println("Bilangan berat adalah genap");
        }else{
            System.out.println("Bilangan berat adalah ganjil");
        }
       
        System.out.println("Masukkan jarak tempuh");
        int jarak = in.nextInt();
        if (jarak % 2 == 0){
            System.out.println("Bilangan jarak adalah genap");
        }else{
            System.out.println("Bilangan jarak adalah ganjil");
        }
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
        if (panjang % 2 == 0){
            System.out.println("Bilangan panjang adalah genap");
        }else{
            System.out.println("Bilangan panjang adalah ganjil");
        }
        
        System.out.println("Masukkan lebar paket");
        int lebar = in.nextInt();
        if (lebar % 2 == 0){
            System.out.println("Bilangan lebar adalah genap");
        }else{
            System.out.println("Bilangan lebar adalah ganjil");
        }
        
        System.out.println("Masukkan tinggi paket");
        int tinggi = in.nextInt();
        if (tinggi % 2 == 0){
            System.out.println("Bilangan tinggi adalah genap");
        }else{
            System.out.println("Bilangan tinggi adalah ganjil");
        }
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