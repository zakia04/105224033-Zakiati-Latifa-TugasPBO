import java.util.Scanner;

public class datamahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Usia: ");
        int usia = input.nextInt();
 
        System.out.print("Masukkan Tinggi Badan: ");
        double tinggiBadan = input.nextDouble(); //input menggunakan koma jangan menggunakan titik
        
        int hasil = (usia*2) + 10 / 5 - 3;
        boolean usiaLebih18 = usia>18;
        boolean tinggiBadanLebih160 = tinggiBadan>160;
        boolean logikaDan = usiaLebih18 && tinggiBadanLebih160;

        System.out.println("Nama\t\t: " + nama + "\nNIM\t\t: " + nim + "\nUsia\t\t: " + usia + "\nTinggi Badan\t: " + tinggiBadan + " cm");
        System.out.println("hasil usia\t\t: " + hasil);
        System.out.println("Apakah usianya lebih dari 18 tahun: " + usiaLebih18);
        System.out.println("Apakah usianya lebih dari 18 tahun dan tingginya lebih dari 160 cm: " + logikaDan);

        //konversi tipe data
        double usiaDouble = (double) usia;   
        int tinggiBadanInt = (int) tinggiBadan;

        System.out.println("Nama\t\t: " + nama + "\nNIM\t\t: " + nim + "\nUsia\t\t: " + usiaDouble + "\nTinggi Badan\t: " + tinggiBadanInt + " cm");

        input.close();
    }
}
