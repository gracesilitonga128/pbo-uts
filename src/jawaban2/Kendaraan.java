package jawaban2;

public class Kendaraan {
    private String jenis;
    private double durasi;

    private static final int HARGA_MOTOR = 2000;
    private static final int HARGA_MOBIL = 5000;
    private static final int HARGA_TRUK = 10000;

    public Kendaraan(String jenis) {
        this.jenis = jenis.toLowerCase();
        this.durasi = 0;
    }

    public void setDurasiManual(double jam) {
        this.durasi = jam;
    }

    public void setDurasiDariJam(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
        if (this.durasi < 0) {
            this.durasi += 24;
        }
    }

    public double hitungBiaya(double durasi) {
        int hargaPerJam = getHargaPerJam();
        double biaya = durasi * hargaPerJam;

        if (durasi > 5) {
            double diskon = biaya * 0.1;
            biaya = biaya - diskon;
        }

        return biaya;
    }

    public double hitungBiaya(int jamMasuk, int jamKeluar) {
        double durasi = jamKeluar - jamMasuk;
        if (durasi < 0) {
            durasi += 24;
        }
        this.durasi = durasi;
        return hitungBiaya(durasi);
    }

    private int getHargaPerJam() {
        switch (jenis) {
            case "motor": return HARGA_MOTOR;
            case "mobil": return HARGA_MOBIL;
            case "truk": return HARGA_TRUK;
            default: return 0;
        }
    }

    public void tampilkanRingkasan() {
        double biaya = hitungBiaya(this.durasi);
        System.out.println("\nRINGKASAN PARKIR");
        System.out.println("Jenis Kendaraan: " + jenis.toUpperCase());
        System.out.println("Durasi Parkir: " + this.durasi + " jam");
        System.out.println("Total Biaya: Rp" + String.format("%,.0f", biaya));
        if (this.durasi > 5) {
            System.out.println("(Diskon 10% diberikan karena parkir lebih dari 5 jam)");
        }
    }

    public String getJenis() {
        return jenis;
    }

    public double getDurasi() {
        return durasi;
    }

    public double getBiaya() {
        return hitungBiaya(this.durasi);
    }
}