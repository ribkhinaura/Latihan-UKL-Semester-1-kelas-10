Latihan Uji Kenaikan Level (UKL)

## Soal Mudah: 
1. Program penghitung ongkos kirim
- Fungsi: Fungsi utama program adalah menghitung total biaya dengan menjumlahkan Biaya Dasar (Biaya per kg * berat) dan Biaya Tambahan Volume.
- Cara Kerja: Program menggunakan logika if-else untuk menentukan biaya.
. biaya per kg = Rp 4.250 untuk jarak <= 10.000 meter; Rp 6.000 untuk jarak > 10.000 meter.
. biaya volume = Rp 50.000 jika volume : panjang * lebar * tinggi >= 100 cm^3.
1.Input berat,jarak,panjang,lebar,tinggi.
2.hitung biaya dasar dan biaya tambahan.
3.print biaya total
- Hasil program : ![Hasil Program Mudah Soal 1](SS_MudahSoal1.png)

2. Program pengecek bilangan ganjil/genap
- Fungsi : Program ini berfungsi untuk menentukan apakah sebuah bilangan bulat yang dimasukkan oleh pengguna adalah bilangan genap atau ganjil.
- Cara kerja : program ini menggunakan operator modulus (%) untuk memeriksa keterbagian bilangan tersebut dengan angka 2.
1.Program meminta pengguna memasukkan bilangan bulat.
2.Bilangan tersebut dibagi dengan 2, dan sisa bagiannya diperiksa
3.Jika sisa bagi adalah 0 artinya genap. sebaliknya artinya ganjil.
- Hasil Program : ![Hasil Program Mudah Soal 2](SS_MudahSoal2.png)

## Soal Sedang
1. Program Perhitungan Faktorial
- Fungsi : Program ini berfungsi untuk menghitung nilai faktorial n dari suatu bilangan bulat positif n yang diinput oleh pengguna.
- Cara kerja :Program menggunakan perulangan (for loop) untuk menghitung hasil perkalian berulang.
1.Program meminta input bilangan bulat positif 
2.Variabel hasil faktorial diinisialisasi menjadi 1.
3.Loop berjalan dari a = 1 hingga a = n.
4.Di setiap iterasi, hasil faktorial dikalikan dengan nilai counter a, sehingga menghasilkan perkalian: 1*2*3*...*n.
5.Hasil akhir dicetak.
- Hasil Program : ![Hasil Program Sedang Soal 1](SS_SedangSoal1.png)

2. Program perhitungan volume tabung
- Fungsi : Program ini berfungsi untuk menghitung Volume Tabung V berdasarkan input Jari-Jari r dan Tinggi t yang dimasukkan pengguna.
- Cara Kerja : rogram ini secara spesifik menguji pemahaman tentang konsep Fungsi (Method) dengan Parameter di Java.
1.Input: Metode main meminta pengguna memasukkan nilai r dan t.
2.Pemanggilan Fungsi: Metode main memanggil fungsi volumeTabung(r, t) dan mengirimkan nilai r dan t sebagai parameter.
3.Perhitungan: Di dalam fungsi volumeTabung:Rumus V=phi*r^2*t diterapkan (dengan phi dibulatkan menjadi 3.14). Hasil volume dikembalikan ke metode main.
4.Output: Metode main mencetak hasil volume yang dikembalikan.
- Hasil Program : ![Hasil Program Sedang Soal 2](SS_SedangSoal2.png)

## Soal Sulit
1. Program hitung rata-rata nilai
- Fungsi : Program ini berfungsi untuk menghitung nilai rata-rata dari serangkaian nilai ujian yang dimasukkan oleh guru. Jumlah data yang dimasukkan (jumlah siswa) ditentukan oleh input awal pengguna.
- Cara kerja Program menggunakan perulangan (for loop) dan akumulasi nilai untuk mendapatkan rata-rata.
1.Input Awal: Program meminta dan menerima jumlah total siswa.
2.Akumulasi Nilai: Program menjalankan loop sebanyak n kali, meminta nilai setiap siswa, dan menjumlahkan semua nilai tersebut ke dalam variabel total (nilai).
3.Perhitungan Rata-Rata: Setelah loop selesai, program menghitung rata-rata dengan rumus rata-rata = total nilai/jumlah siswa.
4.Output: Hasil rata-rata dicetak.
- Hasil Program : ![Hasil Program Sulit Soal 1](SS_SulitSoal1.png)

2. Program Penjumlahan Matriks
- Fungsi : Program ini berfungsi untuk menjumlahkan dua buah matriks A + matriks B yang berordo sama (m * n). Program ini menguji pemahaman tentang konsep Array Dua Dimensi di Java.
- Cara Kerja : Program menggunakan tiga nested loop utama untuk menangani input, perhitungan, dan output.
1.Input Ordo: Pengguna memasukkan jumlah baris m dan kolom n.
2.Input Elemen: Menggunakan nested loop untuk mengisi setiap elemen matriks A dan matriks B.
3.Penjumlahan: Menggunakan nested loop ketiga, program menjumlahkan elemen pada posisi yang bersesuaian: hasil [c][k] = A[c][k] + B[c][k]
4.Output: matriks dicetak ke konsol dalam format baris dan kolom.
- Hasil Program : ![Hasil Program Sulit Soal 2](SS_SulitSoal2.png)