package jawaban2;

public class Kendaraan {
    private String jenisKendaraan;
    private double durasiParkir; // dalam jam

    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
        this.durasiParkir = 0;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public double getDurasiParkir() {
        return durasiParkir;
    }

    public double hitungBiayaParkir(double durasiJam) {
        this.durasiParkir = durasiJam;
        double biayaPerJam = getBiayaPerJam();
        double totalBiaya = durasiJam * biayaPerJam;

        // Diskon 10% jika parkir lebih dari 5 jam
        if (durasiJam > 5) {
            totalBiaya *= 0.9;
        }

        return totalBiaya;
    }

    public double hitungBiayaParkir(int jamMasuk, int jamKeluar) {
        double durasiJam = jamKeluar - jamMasuk;
        return hitungBiayaParkir(durasiJam);
    }

    private double getBiayaPerJam() {
        switch (jenisKendaraan.toLowerCase()) {
            case "motor":
                return 2000;
            case "mobil":
                return 5000;
            case "truk":
                return 9000;
            default:
                return 0;
        }
    }

    public void tampilkanRingkasan(double totalBiaya) {
        System.out.println("---- PARKING SUMMARY ----");
        System.out.printf("Vehicle Type    : %s%n", jenisKendaraan);
        System.out.printf("Parking Time    : %.0f hour(s)%n", durasiParkir);
        System.out.printf("Total Fee       : Rp%.1f%n", totalBiaya);
    }
}