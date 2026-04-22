package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalKendaraan = 0;
        double totalSemuaBiaya = 0;

        System.out.println("======== Welcome to ParkingChan ========");

        String lanjut;
        do {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk) : ");
            String jenisKendaraan = scanner.nextLine();

            Kendaraan kendaraan = new Kendaraan(jenisKendaraan);

            System.out.print("Enter Duration (Manual/Time): ");
            String caraDurasi = scanner.nextLine();

            double totalBiaya = 0;

            if (caraDurasi.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                double jam = Double.parseDouble(scanner.nextLine());
                totalBiaya = kendaraan.hitungBiayaParkir(jam);

            } else if (caraDurasi.equalsIgnoreCase("Time")) {
                System.out.print("Enter entry time  : ");
                int jamMasuk = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter exit time   : ");
                int jamKeluar = Integer.parseInt(scanner.nextLine());
                totalBiaya = kendaraan.hitungBiayaParkir(jamMasuk, jamKeluar);
            }

            System.out.println();
            kendaraan.tampilkanRingkasan(totalBiaya);
            System.out.println();

            totalKendaraan++;
            totalSemuaBiaya += totalBiaya;

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = scanner.nextLine();
            System.out.println();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("======== FINAL REPORT ========");
        System.out.printf("Total Vehicle Final      : %d%n", totalKendaraan);
        System.out.printf("Total Parking Fees Final : %.1f%n", totalSemuaBiaya);
        System.out.println("Thank You.....");

        scanner.close();
    }
}