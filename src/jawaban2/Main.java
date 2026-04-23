package jawaban2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Kendaraan> daftarKendaraan = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("SISTEM PARKIR PARKIRCHAN");

        boolean lanjut = true;
        while (lanjut) {
            System.out.println("\n1. Tambah Kendaraan Parkir");
            System.out.println("2. Tampilkan Ringkasan Akhir dan Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            if (pilihan == 1) {
                tambahKendaraan();
            } else if (pilihan == 2) {
                tampilkanRingkasanAkhir();
                lanjut = false;
            } else {
                System.out.println("Pilihan tidak valid!");
            }
        }
        scanner.close();
    }

    private static void tambahKendaraan() {
        System.out.print("\nMasukkan jenis kendaraan (motor/mobil/truk): ");
        String jenis = scanner.nextLine();

        if (!jenis.equalsIgnoreCase("motor") &&
                !jenis.equalsIgnoreCase("mobil") &&
                !jenis.equalsIgnoreCase("truk")) {
            System.out.println("Jenis kendaraan tidak valid!");
            return;
        }

        Kendaraan kendaraan = new Kendaraan(jenis);

        System.out.println("\nCARA INPUT DURASI PARKIR");
        System.out.println("1. Input langsung jumlah jam");
        System.out.println("2. Input jam masuk dan jam keluar");
        System.out.print("Pilih cara (1/2): ");
        int cara = scanner.nextInt();

        if (cara == 1) {
            System.out.print("Masukkan durasi parkir (jam): ");
            double durasi = scanner.nextDouble();
            kendaraan.setDurasiManual(durasi);
            kendaraan.hitungBiaya(durasi);
            kendaraan.tampilkanRingkasan();
        } else if (cara == 2) {
            System.out.print("Masukkan jam masuk (0-23): ");
            int jamMasuk = scanner.nextInt();
            System.out.print("Masukkan jam keluar (0-23): ");
            int jamKeluar = scanner.nextInt();
            kendaraan.hitungBiaya(jamMasuk, jamKeluar);
            kendaraan.tampilkanRingkasan();
        } else {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        daftarKendaraan.add(kendaraan);
        System.out.println("\nData parkir berhasil dicatat!");
    }

    private static void tampilkanRingkasanAkhir() {
        if (daftarKendaraan.isEmpty()) {
            System.out.println("\nBelum ada data parkir.");
            return;
        }

        System.out.println("\nRINGKASAN AKHIR PARKIR");

        int totalMotor = 0, totalMobil = 0, totalTruk = 0;
        double totalSemuaBiaya = 0;

        for (int i = 0; i < daftarKendaraan.size(); i++) {
            Kendaraan k = daftarKendaraan.get(i);
            double biaya = k.getBiaya();
            totalSemuaBiaya += biaya;

            switch (k.getJenis()) {
                case "motor": totalMotor++; break;
                case "mobil": totalMobil++; break;
                case "truk": totalTruk++; break;
            }

            System.out.println((i+1) + ". " + k.getJenis().toUpperCase() +
                    " - " + k.getDurasi() + " jam - Rp" +
                    String.format("%,.0f", biaya));
        }
        System.out.println("TOTAL KENDARAAN: " + daftarKendaraan.size());
        System.out.println("  - Motor: " + totalMotor);
        System.out.println("  - Mobil: " + totalMobil);
        System.out.println("  - Truk: " + totalTruk);
        System.out.println("TOTAL SEMUA BIAYA PARKIR: Rp" + String.format("%,.0f", totalSemuaBiaya));
    }
}