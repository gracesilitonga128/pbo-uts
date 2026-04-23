package jawaban1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Perusahaan {
    private List<Karyawan> daftarKaryawan;
    private String namaPerusahaan;
    private static final String FILE_NAME = "karyawan_data.csv";

    public Perusahaan(String namaPerusahaan) {
        this.namaPerusahaan = namaPerusahaan;
        this.daftarKaryawan = new ArrayList<>();
    }

    public boolean tambahKaryawan(Karyawan karyawan) {
        if (cariKaryawanById(karyawan.getId()) != null) {
            System.out.println("Error: ID karyawan " + karyawan.getId() + " sudah ada!");
            return false;
        }
        daftarKaryawan.add(karyawan);
        System.out.println("Berhasil menambahkan karyawan: " + karyawan.getNama());
        return true;
    }

    public boolean hapusKaryawan(String id) {
        Karyawan karyawan = cariKaryawanById(id);
        if (karyawan == null) {
            System.out.println("Error: Karyawan dengan ID " + id + " tidak ditemukan!");
            return false;
        }
        daftarKaryawan.remove(karyawan);
        System.out.println("Berhasil menghapus karyawan: " + karyawan.getNama());
        return true;
    }

    public boolean ubahPosisiKaryawan(String id, String posisiBaru) {
        Karyawan karyawan = cariKaryawanById(id);
        if (karyawan == null) {
            System.out.println("Error: Karyawan dengan ID " + id + " tidak ditemukan!");
            return false;
        }
        String posisiLama = karyawan.getPosisi();
        karyawan.setPosisi(posisiBaru);
        System.out.println("Berhasil mengubah posisi karyawan " + karyawan.getNama() +
                " dari '" + posisiLama + "' menjadi '" + posisiBaru + "'");
        return true;
    }

    public boolean ubahGajiKaryawan(String id, double gajiBaru) {
        Karyawan karyawan = cariKaryawanById(id);
        if (karyawan == null) {
            System.out.println("Error: Karyawan dengan ID " + id + " tidak ditemukan!");
            return false;
        }
        double gajiLama = karyawan.getGaji();
        karyawan.setGaji(gajiBaru);
        System.out.println("Berhasil mengubah gaji karyawan " + karyawan.getNama() +
                " dari Rp" + String.format("%,.2f", gajiLama) +
                " menjadi Rp" + String.format("%,.2f", karyawan.getGaji()));
        return true;
    }

    public void tampilkanSemuaKaryawan() {
        System.out.println("\nDAFTAR KARYAWAN " + namaPerusahaan.toUpperCase());
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }
        System.out.println("Total karyawan: " + daftarKaryawan.size());
        System.out.println("------------------------");
        for (Karyawan k : daftarKaryawan) {
            k.tampilkanInfo();
        }
    }

    public Karyawan cariKaryawanById(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    public List<Karyawan> cariKaryawanByNama(String nama) {
        return daftarKaryawan.stream()
                .filter(k -> k.getNama().toLowerCase().contains(nama.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Karyawan> filterByPosisi(String posisi) {
        return daftarKaryawan.stream()
                .filter(k -> k.getPosisi().equalsIgnoreCase(posisi))
                .collect(Collectors.toList());
    }

    public List<Karyawan> filterByDivisi(String divisi) {
        return daftarKaryawan.stream()
                .filter(k -> k.getDivisi().equalsIgnoreCase(divisi))
                .collect(Collectors.toList());
    }

    public double getTotalGaji() {
        return daftarKaryawan.stream().mapToDouble(Karyawan::getGaji).sum();
    }

    public double getRataRataGaji() {
        if (daftarKaryawan.isEmpty()) return 0;
        return getTotalGaji() / daftarKaryawan.size();
    }

    public double getGajiTertinggi() {
        return daftarKaryawan.stream().mapToDouble(Karyawan::getGaji).max().orElse(0);
    }

    public double getGajiTerendah() {
        return daftarKaryawan.stream().mapToDouble(Karyawan::getGaji).min().orElse(0);
    }

    public void laporanTotalGaji() {
        System.out.println("\nLAPORAN TOTAL GAJI");
        System.out.println("Total Gaji Semua Karyawan: Rp" + String.format("%,.2f", getTotalGaji()));
        System.out.println("Rata-rata Gaji: Rp" + String.format("%,.2f", getRataRataGaji()));
        System.out.println("Gaji Tertinggi: Rp" + String.format("%,.2f", getGajiTertinggi()));
        System.out.println("Gaji Terendah: Rp" + String.format("%,.2f", getGajiTerendah()));
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Karyawan k : daftarKaryawan) {
                writer.println(k.toCSV());
            }
            System.out.println("Data berhasil disimpan ke file " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Error menyimpan data: " + e.getMessage());
        }
    }

    public void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("File data belum ada. Akan dibuat saat pertama kali simpan.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            daftarKaryawan.clear();
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    daftarKaryawan.add(Karyawan.fromCSV(line));
                }
            }
            System.out.println("Data berhasil dimuat dari file " + FILE_NAME + " (" + daftarKaryawan.size() + " karyawan)");
        } catch (IOException e) {
            System.out.println("Error memuat data: " + e.getMessage());
        }
    }

    public int getJumlahKaryawan() {
        return daftarKaryawan.size();
    }

    public List<String> getAllPosisi() {
        return daftarKaryawan.stream().map(Karyawan::getPosisi).distinct().collect(Collectors.toList());
    }

    public List<String> getAllDivisi() {
        return daftarKaryawan.stream().map(Karyawan::getDivisi).distinct().collect(Collectors.toList());
    }
}