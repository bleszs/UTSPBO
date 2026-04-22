package jawaban3;

import java.util.Random;

public class LotreBoard {
    // Atribut
    private char[][] board;     // status tampilan: '*' belum dibuka, 'O' aman, 'X' bom
    private boolean[][] revealed; // apakah kotak sudah dibuka
    private int[][] data;       // data asli: 0 = aman, 1 = bom

    private static final int ROWS = 4;
    private static final int COLS = 5;
    private static final int TOTAL_BOMBS = 2;

    // Constructor
    public LotreBoard() {
        board = new char[ROWS][COLS];
        revealed = new boolean[ROWS][COLS];
        data = new int[ROWS][COLS];

        // Inisialisasi semua kotak belum dibuka
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0; // default aman
            }
        }

        generateBoard();
    }

    // Menghasilkan papan dengan 2 bom di posisi acak
    public void generateBoard() {
        Random random = new Random();
        int bombsPlaced = 0;

        while (bombsPlaced < TOTAL_BOMBS) {
            int row = random.nextInt(ROWS);
            int col = random.nextInt(COLS);

            if (data[row][col] == 0) {
                data[row][col] = 1; // pasang bom
                bombsPlaced++;
            }
        }
    }

    // Menampilkan papan saat ini ke layar
    public void displayBoard() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j]);
                if (j < COLS - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }

    // Memproses tebakan pemain
    // return false jika bom, true jika aman
    public boolean guess(int row, int col) {
        // Cek jika sudah dibuka sebelumnya
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true;
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            // Bom ditemukan - tampilkan semua bom
            board[row][col] = 'X';
            revealAllBombs();
            return false;
        } else {
            // Aman
            board[row][col] = 'O';
            return true;
        }
    }

    // Membuka semua bom di papan (saat game over)
    private void revealAllBombs() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (data[i][j] == 1) {
                    board[i][j] = 'X';
                }
            }
        }
    }

    // Membuka semua kotak aman (saat menang)
    private void revealAllSafe() {
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (data[i][j] == 0) {
                    board[i][j] = 'O';
                }
            }
        }
    }

    // Mengecek apakah permainan selesai
    // (menemukan bom atau berhasil membuka semua kotak aman)
    public boolean isGameOver() {
        int safeRevealed = 0;
        int totalSafe = ROWS * COLS - TOTAL_BOMBS; // 18 kotak aman

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (data[i][j] == 0 && revealed[i][j]) {
                    safeRevealed++;
                }
                // Jika ada bom yang sudah terungkap → game over kalah
                if (data[i][j] == 1 && revealed[i][j]) {
                    return true;
                }
            }
        }

        // Jika semua kotak aman sudah dibuka → game over menang
        if (safeRevealed == totalSafe) {
            revealAllSafe();
            return true;
        }

        return false;
    }

    // Cek apakah pemain menang (semua kotak aman terbuka)
    public boolean isWin() {
        int safeRevealed = 0;
        int totalSafe = ROWS * COLS - TOTAL_BOMBS;

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (data[i][j] == 0 && revealed[i][j]) {
                    safeRevealed++;
                }
            }
        }
        return safeRevealed == totalSafe;
    }
}