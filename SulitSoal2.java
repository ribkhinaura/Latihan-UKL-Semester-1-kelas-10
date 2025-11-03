import java.util.Scanner;

public class SulitSoal2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Masukkan jumlah baris (m) : ");
        int m = in.nextInt();
        System.out.println("Masukkan jumlah kolom (n) : ");
        int n = in.nextInt();

        int[][] matrixA = new int[m][n];
        int[][] matrixB = new int[m][n];
        int[][] matrixhasil = new int[m][n];

        System.out.println("Masukkan elemen matrix A : ");
        for (int a = 0; a < m; a++) {
            for (int i = 0; i < n; i++) {
                System.out.print("Elemen [" + a + "][" + i + "] : ");
                matrixA[a][i] = in.nextInt();
            }
        }

        System.out.println("Masukkan elemen matrix B : ");
        for (int b = 0; b < m; b++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Elemen [" + b + "][" + j + "] : ");
                matrixB[b][j] = in.nextInt();
            }
        }

        System.out.println("Hasil penjumlahan matrix A dan B adalah : ");
        for (int c = 0; c < m; c++) {
            for (int k = 0; k < n; k++) {
                matrixhasil[c][k] = matrixA[c][k] + matrixB[c][k];
                System.out.print(matrixhasil[c][k] + "\t");
            }
            System.out.println();
        }
        in.close();
    }   

}