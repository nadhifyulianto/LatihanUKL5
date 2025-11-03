package Latihan;

import java.util.Scanner;

public class LatihanUKL5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukan jumlah Siswa");
        int jumlahSiswa = input.nextInt();

        double totalNilai = 0;

        for (int i = 1; i <= jumlahSiswa; i++){
            System.out.print("masukan nilai siswa ke "+i+" :");
            double angka = input.nextDouble();
            totalNilai += angka;
        }
        double rataRata = totalNilai / jumlahSiswa;
        System.out.println("Rata-rata nilai siswa adalah: " + rataRata);
        input.close(); 
    }
}
