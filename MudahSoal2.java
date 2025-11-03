import java.util.Scanner;

public class MudahSoal2 {
    public static void main (String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.println ("Masukkan bilangan");
        int bilangan = in.nextInt();
        if (bilangan % 2 == 0){
            System.out.println("Bilangan adalah genap");
        }else{
            System.out.println("Bilangan adalah ganjil");
        }
        in.close();
    }

}
