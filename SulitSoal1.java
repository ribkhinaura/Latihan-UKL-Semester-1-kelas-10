import java.util.Scanner;

public class SulitSoal1 {
    public static void main(String[] args) {
        Scanner in = new Scanner (System.in);
        System.out.println("Masukkan jumlah siswa");
        int siswa = in.nextInt();
        
        int nilai = 0;
        for (int a = 1; a <= siswa; a++){
            System.out.println("Masukkan nilai siswa ke-" + a);
            int nilaiSiswa = in.nextInt();
            nilai += nilaiSiswa;
        }

        int rataNilai = nilai / siswa;
        System.out.println("Rata-rata nilai siswa adalah " + rataNilai);
    
     in.close();
    }

    
}
