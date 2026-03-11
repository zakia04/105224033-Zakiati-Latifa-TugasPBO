import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        // 1. Deklarasi Array
        int[] nilaiMahasiswa = new int[jumlah];

        // 2. Perulangan untuk Input Nilai
        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            int tempNilai = input.nextInt();

            // 3. Perbandingan (Validation)
            if (tempNilai < 0 || tempNilai > 100) {
                System.out.println("Nilai tidak valid! Masukkan antara 0-100.");
                i--; // Mengulang input untuk indeks yang sama
            } else {
                nilaiMahasiswa[i] = tempNilai;
            }
        }

        // --- KERJAKAN LOGIKA DI BAWAH INI ---
        // 4. Hitung Rata-rata, Tertinggi, Terendah
        float rataRata = 0;
        int nilaiTertinggi = nilaiMahasiswa[0];
        int nilaiTerendah = nilaiMahasiswa[0];
        int jumlahLulus = 0;
        int jumlahDiAtasRata = 0;
        for (int i = 0; i < jumlah; i++) {
            rataRata += nilaiMahasiswa[i];
            if (nilaiMahasiswa[i] > nilaiTertinggi) {
                nilaiTertinggi = nilaiMahasiswa[i];
            }
            if (nilaiMahasiswa[i] < nilaiTerendah) {
                nilaiTerendah = nilaiMahasiswa[i];
            }
            if (nilaiMahasiswa[i] > 70) {
                jumlahLulus++;
            }
        }

        rataRata = rataRata / jumlah;
            for(int i = 0; i < jumlah; i++){
                if (nilaiMahasiswa[i] >= rataRata){
                    jumlahDiAtasRata++;
                }
            }
        
        // 5. Tampilkan Hasil dan Status Kelulusan

        System.out.println("\n----- HASIL ANALISIS -----");
        for (int i = 0; i < jumlah; i++){
            if (nilaiMahasiswa[i] > 70) {
                System.out.println("Mahasiswa " + (i+1) + ": " + nilaiMahasiswa[i] + " (Lulus)");
            } else {
                System.out.println("Mahasiswa " + (i+1) + ": " + nilaiMahasiswa[i] + " (Tidak Lulus)");
            }
        }
        System.out.println("\n--------------------------\n");
        System.out.printf("Nilai Rata-Rata: %.2f\n" , rataRata);
        System.out.println("Nilai Tertinggi: " + nilaiTertinggi);
        System.out.println("Nilai Terendah: " + nilaiTerendah);
        System.out.println("Jumlah Mahasiswa Lulus: " + jumlahLulus);
        System.out.println("Jumlah Mahasiswa di Atas Rata-Rata: " + jumlahDiAtasRata);
        System.out.println("======================================");

        
        input.close();
    }
}