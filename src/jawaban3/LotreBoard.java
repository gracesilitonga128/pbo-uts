package jawaban3;

import java.util.Random;

public class LotreBoard {
    private char[][] board;
    private boolean[][] revealed;
    private int[][] data;
    private int amanTersisa;
    private boolean gameOver;
    private boolean menang;

    public LotreBoard() {
        board = new char[4][5];
        revealed = new boolean[4][5];
        data = new int[4][5];
        amanTersisa = 18;
        gameOver = false;
        menang = false;
        generateBoard();
    }

    public void generateBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                data[i][j] = 0;
                board[i][j] = '*';
                revealed[i][j] = false;
            }
        }

        Random rand = new Random();
        int bomDitempatkan = 0;

        while (bomDitempatkan < 2) {
            int baris = rand.nextInt(4);
            int kolom = rand.nextInt(5);

            if (data[baris][kolom] == 0) {
                data[baris][kolom] = 1;
                bomDitempatkan++;
            }
        }
    }

    public void displayBoard() {
        System.out.println("\n   1 2 3 4 5");
        for (int i = 0; i < 4; i++) {
            System.out.print((i + 1) + "  ");
            for (int j = 0; j < 5; j++) {
                if (revealed[i][j]) {
                    if (data[i][j] == 1) {
                        System.out.print("X ");
                    } else {
                        System.out.print("O ");
                    }
                } else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }
        System.out.println("\n* = belum digosok, O = aman, X = bom");
        System.out.println("Sisa kotak aman: " + amanTersisa);
    }

    public boolean guess(int row, int col) {
        if (gameOver) {
            System.out.println("Permainan sudah selesai!");
            return false;
        }

        if (row < 0 || row >= 4 || col < 0 || col >= 5) {
            System.out.println("Posisi tidak valid! Baris 1-4, Kolom 1-5");
            return true;
        }

        if (revealed[row][col]) {
            System.out.println("Kotak ini sudah digosok!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            gameOver = true;
            menang = false;
            System.out.println("\nBOOM! YAAHHH... Anda terkena bom WKWKWKWK! Permainan berakhir.");
            return false;
        } else {
            amanTersisa--;
            System.out.println("\nAman! Kotak ini tidak berisi bom.");

            if (amanTersisa == 0) {
                gameOver = true;
                menang = true;
                System.out.println("\nSELAMAT! YEYYY! Anda berhasil membuka semua 18 kotak aman!");
            }
            return true;
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isMenang() {
        return menang;
    }

    public void revealBombLocations() {
        System.out.println("\nPETA LOTRE (A = Aman, B = Bom):");
        System.out.println("   1 2 3 4 5");
        for (int i = 0; i < 4; i++) {
            System.out.print((i + 1) + "  ");
            for (int j = 0; j < 5; j++) {
                if (data[i][j] == 1) {
                    System.out.print("B ");
                } else {
                    System.out.print("A ");
                }
            }
            System.out.println();
        }
    }
}