package jawaban1;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Perusahaan perusahaan;

    public static void main(String[] args) {
        System.out.print("Masukkan nama perusahaan: ");
        String namaPerusahaan = scanner.nextLine();
        perusahaan = new Perusahaan(namaPerusahaan);

        perusahaan.loadFromFile();

        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu (0-11): ");
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1: tambahKaryawan(); break;
                case 2: hapusKaryawan(); break;
                case 3: ubahPosisi(); break;
                case 4: ubahGaji(); break;
                case 5: tampilkanSemuaKaryawan(); break;
                case 6: cariKaryawan(); break;
                case 7: filterKaryawan(); break;
                case 8: laporanTotalGaji(); break;
                case 9: simpanData(); break;
                case 10: muatData(); break;
                case 11: lihatStatistik(); break;
                case 0:
                    simpanSebelumKeluar();
                    System.out.println("Terima kasih telah menggunakan program ini!");
                    break;
                default: System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);

        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\nSISTEM MANAJEMEN DATA KARYAWAN");
        System.out.println("1. Tambah Karyawan");
        System.out.println("2. Hapus Karyawan");
        System.out.println("3. Ubah Posisi Karyawan");
        System.out.println("4. Ubah Gaji Karyawan");
        System.out.println("5. Tampilkan Semua Karyawan");
        System.out.println("6. Cari Karyawan");
        System.out.println("7. Filter Karyawan (Posisi/Divisi)");
        System.out.println("8. Laporan Total Gaji");
        System.out.println("9. Simpan Data ke File");
        System.out.println("10. Muat Data dari File");
        System.out.println("11. Statistik Karyawan");
        System.out.println("0. Keluar");
    }

    private static void tambahKaryawan() {
        System.out.println("\nTAMBAH KARYAWAN BARU");
        System.out.print("ID Karyawan: ");
        String id = scanner.nextLine();
        System.out.print("Nama Karyawan: ");
        String nama = scanner.nextLine();
        System.out.print("Posisi: ");
        String posisi = scanner.nextLine();
        System.out.print("Gaji: Rp");
        double gaji = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Tanggal Bergabung (dd/mm/yyyy) [Enter untuk skip]: ");
        String tanggal = scanner.nextLine();
        System.out.print("Divisi [Enter untuk skip]: ");
        String divisi = scanner.nextLine();

        Karyawan karyawan;
        if (tanggal.isEmpty() || divisi.isEmpty()) {
            karyawan = new Karyawan(id, nama, posisi, gaji);
            if (!tanggal.isEmpty()) karyawan.setTanggalBergabung(tanggal);
            if (!divisi.isEmpty()) karyawan.setDivisi(divisi);
        } else {
            karyawan = new Karyawan(id, nama, posisi, gaji, tanggal, divisi);
        }
        perusahaan.tambahKaryawan(karyawan);
    }

    private static void hapusKaryawan() {
        System.out.println("\nHAPUS KARYAWAN");
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine();
        perusahaan.hapusKaryawan(id);
    }

    private static void ubahPosisi() {
        System.out.println("\nUBAH POSISI KARYAWAN");
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine();
        System.out.print("Masukkan posisi baru: ");
        String posisiBaru = scanner.nextLine();
        perusahaan.ubahPosisiKaryawan(id, posisiBaru);
    }

    private static void ubahGaji() {
        System.out.println("\nUBAH GAJI KARYAWAN");
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine();
        System.out.print("Masukkan gaji baru: Rp");
        double gajiBaru = scanner.nextDouble();
        scanner.nextLine();
        perusahaan.ubahGajiKaryawan(id, gajiBaru);
    }

    private static void tampilkanSemuaKaryawan() {
        perusahaan.tampilkanSemuaKaryawan();
    }

    private static void cariKaryawan() {
        System.out.println("\nCARI KARYAWAN");
        System.out.print("Cari berdasarkan (1: ID, 2: Nama): ");
        int pilihan = scanner.nextInt();
        scanner.nextLine();

        if (pilihan == 1) {
            System.out.print("Masukkan ID: ");
            String id = scanner.nextLine();
            Karyawan k = perusahaan.cariKaryawanById(id);
            if (k != null) {
                System.out.println("\nHasil pencarian:");
                k.tampilkanInfo();
            } else {
                System.out.println("Karyawan dengan ID " + id + " tidak ditemukan.");
            }
        } else if (pilihan == 2) {
            System.out.print("Masukkan Nama: ");
            String nama = scanner.nextLine();
            List<Karyawan> hasil = perusahaan.cariKaryawanByNama(nama);
            if (!hasil.isEmpty()) {
                System.out.println("\nHasil pencarian (" + hasil.size() + " karyawan ditemukan):");
                for (Karyawan k : hasil) {
                    k.tampilkanInfo();
                }
            } else {
                System.out.println("Karyawan dengan nama '" + nama + "' tidak ditemukan.");
            }
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static void filterKaryawan() {
        System.out.println("\nFILTER KARYAWAN");
        System.out.print("Filter berdasarkan (1: Posisi, 2: Divisi): ");
        int pilihan = scanner.nextInt();
        scanner.nextLine();

        List<Karyawan> hasil = null;

        if (pilihan == 1) {
            System.out.print("Masukkan posisi: ");
            String posisi = scanner.nextLine();
            hasil = perusahaan.filterByPosisi(posisi);
            System.out.println("\nKaryawan dengan posisi '" + posisi + "' (" + hasil.size() + " orang):");
        } else if (pilihan == 2) {
            System.out.print("Masukkan divisi: ");
            String divisi = scanner.nextLine();
            hasil = perusahaan.filterByDivisi(divisi);
            System.out.println("\nKaryawan dengan divisi '" + divisi + "' (" + hasil.size() + " orang):");
        } else {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        if (hasil != null) {
            if (hasil.isEmpty()) {
                System.out.println("Tidak ada karyawan yang sesuai.");
            } else {
                System.out.println("------------------------");
                for (Karyawan k : hasil) {
                    k.tampilkanInfo();
                }
            }
        }
    }

    private static void laporanTotalGaji() {
        perusahaan.laporanTotalGaji();
    }

    private static void simpanData() {
        perusahaan.saveToFile();
    }

    private static void muatData() {
        perusahaan.loadFromFile();
    }

    private static void lihatStatistik() {
        System.out.println("\nSTATISTIK KARYAWAN");
        int jumlah = perusahaan.getJumlahKaryawan();

        if (jumlah > 0) {
            System.out.println("Total Karyawan: " + jumlah);
            System.out.println("Total Gaji: Rp" + String.format("%,.2f", perusahaan.getTotalGaji()));
            System.out.println("Rata-rata Gaji: Rp" + String.format("%,.2f", perusahaan.getRataRataGaji()));
            System.out.println("\nDaftar Posisi yang Tersedia:");
            for (String posisi : perusahaan.getAllPosisi()) {
                System.out.println("  - " + posisi);
            }
            System.out.println("\nDaftar Divisi yang Tersedia:");
            for (String divisi : perusahaan.getAllDivisi()) {
                if (!divisi.equals("-")) {
                    System.out.println("  - " + divisi);
                }
            }
        } else {
            System.out.println("Belum ada data karyawan");
        }
    }

    private static void simpanSebelumKeluar() {
        System.out.print("\nSimpan data sebelum keluar? (y/n): ");
        String jawab = scanner.nextLine();
        if (jawab.equalsIgnoreCase("y")) {
            perusahaan.saveToFile();
        }
    }
}