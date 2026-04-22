package jawaban1;

import java.util.ArrayList;
import java.util.List;

public class Perusahaan {
    private List<Karyawan> daftarKaryawan;

    public Perusahaan() {
        this.daftarKaryawan = new ArrayList<>();
    }

    public void menambahKaryawan(Karyawan karyawan) {
        if (karyawan == null) {
            throw new IllegalArgumentException("Karyawan tidak boleh null!");
        }

        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(karyawan.getId())) {
                throw new IllegalArgumentException("ID karyawan " + karyawan.getId() +
                        " sudah ada di daftar!");
            }
        }

        daftarKaryawan.add(karyawan);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    public void menghapusKaryawan(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID tidak boleh kosong!");
        }

        boolean ditemukan = false;
        for (int i = 0; i < daftarKaryawan.size(); i++) {
            if (daftarKaryawan.get(i).getId().equals(id)) {
                daftarKaryawan.remove(i);
                System.out.println("Karyawan berhasil dihapus.");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
        }
    }

    public void ubahPosisiKaryawan(String id, String posisiBaru) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID tidak boleh kosong!");
        }
        if (posisiBaru == null || posisiBaru.isEmpty()) {
            throw new IllegalArgumentException("Posisi baru tidak boleh kosong!");
        }

        boolean ditemukan = false;
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.ubahPosisi(posisiBaru);
                System.out.println("Posisi karyawan berhasil diubah.");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
        }
    }

    public void ubahGajiKaryawan(String id, double gajiBaru) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID tidak boleh kosong!");
        }
        if (gajiBaru < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh negatif!");
        }

        boolean ditemukan = false;
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.ubahGaji(gajiBaru);
                System.out.println("Gaji karyawan berhasil diubah.");
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
        }
    }

    public Karyawan cariKaryawan(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID tidak boleh kosong!");
        }

        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    public void tampilkanSemuaKaryawan() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Daftar karyawan kosong.");
            return;
        }

        System.out.println("\n=== DAFTAR KARYAWAN ===");
        for (Karyawan k : daftarKaryawan) {
            System.out.println(k);
        }
    }

    public int getJumlahKaryawan() {
        return daftarKaryawan.size();
    }

    public List<Karyawan> getDaftarKaryawan() {
        return new ArrayList<>(daftarKaryawan);
    }
}