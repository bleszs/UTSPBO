package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard lotreBoard = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        lotreBoard.displayBoard();

        boolean gameOver = false;

        while (!gameOver) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom) : ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            boolean aman = lotreBoard.guess(row, col);

            if (!aman) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                lotreBoard.displayBoard();
                gameOver = true;
            } else {
                System.out.println("Kotak Aman");
                lotreBoard.displayBoard();

                if (lotreBoard.isWin()) {
                    System.out.println("Selamat anda menang");
                    gameOver = true;
                }
            }
        }

        scanner.close();
    }
}