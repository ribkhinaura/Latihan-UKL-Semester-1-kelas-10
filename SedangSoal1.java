import java.util.Scanner;

public class SedangSoal1 {
    public static void main(String[] args) {
    Scanner in = new Scanner (System.in);
    System.out.println("Masukkan bilangan bulat positif");
    int bilbul = in.nextInt();

    int faktorial = 1;
    for (int a = 1; a <= bilbul; a++){
        faktorial = faktorial * a;
    }
        System.out.println("Nilai faktorial dari " + bilbul + " adalah " + faktorial);
        in.close();
    }
}
