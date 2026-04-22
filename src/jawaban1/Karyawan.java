package jawaban1;

public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;
    private String tanggalBergabung;
    private String divisi;
    private double dll; //opsional

    public Karyawan(String id, String nama, String posisi, double gaji) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID karyawan tidak boleh kosong!");
        }
        if (nama == null || nama.isEmpty()) {
            throw new IllegalArgumentException("Nama karyawan tidak boleh kosong!");
        }
        if (posisi == null || posisi.isEmpty()) {
            throw new IllegalArgumentException("Posisi karyawan tidak boleh kosong!");
        }
        if (gaji < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh negatif!");
        }

        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
    }

    public Karyawan(String id, String nama, String posisi, double gaji,
                    String tanggalBergabung, String divisi, double dll) {
        this(id, nama, posisi, gaji);
        this.tanggalBergabung = tanggalBergabung;
        this.divisi = divisi;
        this.dll = dll;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID karyawan tidak boleh kosong!");
        }
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.isEmpty()) {
            throw new IllegalArgumentException("Nama karyawan tidak boleh kosong!");
        }
        this.nama = nama;
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        if (posisi == null || posisi.isEmpty()) {
            throw new IllegalArgumentException("Posisi karyawan tidak boleh kosong!");
        }
        this.posisi = posisi;
    }

    public double getGaji() {
        return gaji;
    }

    public void setGaji(double gaji) {
        if (gaji < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh negatif!");
        }
        this.gaji = gaji;
    }

    public String getTanggalBergabung() {
        return tanggalBergabung;
    }

    public void setTanggalBergabung(String tanggalBergabung) {
        this.tanggalBergabung = tanggalBergabung;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public double getDll() {
        return dll;
    }

    public void setDll(double dll) {
        this.dll = dll;
    }

    public void ubahPosisi(String posisiBaru) {
        if (posisiBaru == null || posisiBaru.isEmpty()) {
            throw new IllegalArgumentException("Posisi baru tidak boleh kosong!");
        }
        this.posisi = posisiBaru;
    }

    public void ubahGaji(double gajiBaru) {
        if (gajiBaru < 0) {
            throw new IllegalArgumentException("Gaji tidak boleh negatif!");
        }
        this.gaji = gajiBaru;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nama: " + nama + ", Posisi: " + posisi +
               ", Gaji: Rp" + String.format("%.1f", gaji);
    }
}

