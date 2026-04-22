package jawaban1;

import java.util.Scanner;

public class Main {
    private static Perusahaan perusahaan = new Perusahaan();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            System.out.print("Masukkan pilihan: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            switch (pilihan) {
                case 1:
                    tambahKaryawan();
                    break;
                case 2:
                    hapusKaryawan();
                    break;
                case 3:
                    ubahPosisiKaryawan();
                    break;
                case 4:
                    ubahGajiKaryawan();
                    break;
                case 5:
                    tampilkanSemuaKaryawan();
                    break;
                case 6:
                    cariKaryawan();
                    break;
                case 0:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n=== SISTEM MANAJEMEN KARYAWAN ===");
        System.out.println("1. Tambah Karyawan");
        System.out.println("2. Hapus Karyawan");
        System.out.println("3. Ubah Posisi");
        System.out.println("4. Ubah Gaji");
        System.out.println("5. Tampilkan Semua Karyawan");
        System.out.println("6. Cari Karyawan");
        System.out.println("0. Keluar");
    }

    private static void tambahKaryawan() {
        try {
            System.out.print("Masukkan ID: ");
            String id = scanner.nextLine();

            System.out.print("Masukkan Nama: ");
            String nama = scanner.nextLine();

            System.out.print("Masukkan Posisi: ");
            String posisi = scanner.nextLine();

            System.out.print("Masukkan Gaji: ");
            double gaji = scanner.nextDouble();
            scanner.nextLine(); // Konsumsi newline

            Karyawan karyawan = new Karyawan(id, nama, posisi, gaji);
            perusahaan.menambahKaryawan(karyawan);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void hapusKaryawan() {
        try {
            System.out.print("Masukkan ID karyawan yang akan dihapus: ");
            String id = scanner.nextLine();
            perusahaan.menghapusKaryawan(id);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ubahPosisiKaryawan() {
        try {
            System.out.print("Masukkan ID karyawan: ");
            String id = scanner.nextLine();

            System.out.print("Masukkan posisi baru: ");
            String posisiBaru = scanner.nextLine();

            perusahaan.ubahPosisiKaryawan(id, posisiBaru);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void ubahGajiKaryawan() {
        try {
            System.out.print("Masukkan ID karyawan: ");
            String id = scanner.nextLine();

            System.out.print("Masukkan gaji baru: ");
            double gajiBaru = scanner.nextDouble();
            scanner.nextLine(); // Konsumsi newline

            perusahaan.ubahGajiKaryawan(id, gajiBaru);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void tampilkanSemuaKaryawan() {
        perusahaan.tampilkanSemuaKaryawan();
    }

    private static void cariKaryawan() {
        try {
            System.out.print("Masukkan ID karyawan yang akan dicari: ");
            String id = scanner.nextLine();

            Karyawan karyawan = perusahaan.cariKaryawan(id);
            if (karyawan != null) {
                System.out.println(karyawan);
            } else {
                System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

