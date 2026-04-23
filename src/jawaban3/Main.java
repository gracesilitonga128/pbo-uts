package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("LOTRE GOSOK");
        System.out.println("Cari 18 kotak aman dan hindari 2 bom!");
        System.out.println("Papan terdiri dari 4 baris dan 5 kolom");

        boolean mainLagi = true;

        while (mainLagi) {
            LotreBoard game = new LotreBoard();

            while (!game.isGameOver()) {
                game.displayBoard();
                System.out.print("\nMasukkan baris (1-4): ");
                int baris = scanner.nextInt() - 1;
                System.out.print("Masukkan kolom (1-5): ");
                int kolom = scanner.nextInt() - 1;

                game.guess(baris, kolom);
            }

            System.out.println();

            if (game.isMenang()) {
                game.displayBoard();
                System.out.println("\nANDA MENANG!");
            } else {
                System.out.println("ANDA KALAH!");
                game.revealBombLocations();
            }

            System.out.print("\nMain lagi? (y/n): ");
            scanner.nextLine();
            String jawab = scanner.nextLine();
            mainLagi = jawab.equalsIgnoreCase("y");
        }

        System.out.println("Terima kasih telah bermain Lotre Gosok!");
        scanner.close();
    }
}