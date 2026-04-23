package jawaban1;

import java.io.Serializable;

public class Karyawan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String nama;
    private String posisi;
    private double gaji;
    private String tanggalBergabung;
    private String divisi;

    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        setGaji(gaji);
        this.tanggalBergabung = "-";
        this.divisi = "-";
    }

    public Karyawan(String id, String nama, String posisi, double gaji,
                    String tanggalBergabung, String divisi) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        setGaji(gaji);
        this.tanggalBergabung = tanggalBergabung;
        this.divisi = divisi;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getPosisi() { return posisi; }
    public void setPosisi(String posisi) { this.posisi = posisi; }
    public double getGaji() { return gaji; }

    public void setGaji(double gaji) {
        if (gaji < 0) {
            System.out.println("Error: Gaji tidak boleh negatif! Gaji diatur ke 0.");
            this.gaji = 0;
        } else {
            this.gaji = gaji;
        }
    }

    public String getTanggalBergabung() { return tanggalBergabung; }
    public void setTanggalBergabung(String tanggalBergabung) { this.tanggalBergabung = tanggalBergabung; }
    public String getDivisi() { return divisi; }
    public void setDivisi(String divisi) { this.divisi = divisi; }

    public void tampilkanInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nama: " + nama);
        System.out.println("Posisi: " + posisi);
        System.out.println("Gaji: Rp" + String.format("%,.2f", gaji));
        System.out.println("Tanggal Bergabung: " + tanggalBergabung);
        System.out.println("Divisi: " + divisi);
        System.out.println("------------------------");
    }

    public String toCSV() {
        return id + "," + nama + "," + posisi + "," + gaji + "," + tanggalBergabung + "," + divisi;
    }

    public static Karyawan fromCSV(String csvLine) {
        String[] data = csvLine.split(",");
        return new Karyawan(data[0], data[1], data[2], Double.parseDouble(data[3]), data[4], data[5]);
    }
}