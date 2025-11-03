import java.util.Scanner;

public class SedangSoal2 {
    
    public static double volumeTabung(int r, int t) {
        double phi = 3.14;
        double volume = phi * r * r * t;
        return volume;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.println("Masukkan jari-jari alas tabung");
        int r = in .nextInt();
        System.out.println("Masukkan tinggi tabung");
        int t = in.nextInt();

        double volume = volumeTabung(r, t);
        System.out.println("Volume tabung adalah " + volume);

        in.close();
    }
}
