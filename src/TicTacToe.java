import java.util.Scanner;

public class TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean playAgain;

        do {
            clearBoard();
            String currentPlayer = "X";
            int moveCount = 0;
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int row = SafeInput.getRangedInt(in, currentPlayer + " enter row (1-3): ", 1, 3) - 1;
                int col = SafeInput.getRangedInt(in, currentPlayer + " enter column (1-3): ", 1, 3) - 1;

                while (!isValidMove(row, col)) {
                    System.out.println("That spot is taken! Try again.");
                    row = SafeInput.getRangedInt(in, "Enter row (1-3): ", 1, 3) - 1;
                    col = SafeInput.getRangedInt(in, "Enter column (1-3): ", 1, 3) - 1;
                }

                board[row][col] = currentPlayer;
                moveCount++;

                if (moveCount >= 5) {
                    if (isWin(currentPlayer)) {
                        display();
                        System.out.println(currentPlayer + " WINS!");
                        gameOver = true;
                        continue;
                    }

                    if (isTie()) {
                        display();
                        System.out.println("It's a TIE!");
                        gameOver = true;
                        continue;
                    }
                }

                // --- switch player ---
                currentPlayer = currentPlayer.equals("X") ? "O" : "X";
            }

            playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
        } while (playAgain);

        System.out.println("Thanks for playing!");
    }


    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }

    private static void display() {
        System.out.println("\n   1   2   3");
        for (int r = 0; r < ROWS; r++) {
            System.out.print((r + 1) + "  ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c]);
                if (c < COLS - 1) System.out.print(" | ");
            }
            if (r < ROWS - 1)
                System.out.println("\n  ---+---+---");
        }
        System.out.println("\n");
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagnalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) &&
                    board[r][1].equals(player) &&
                    board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) &&
                    board[1][c].equals(player) &&
                    board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        // main diagonal
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player))
            return true;

        // opposite diagonal
        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player))
            return true;

        return false;
    }

    private static boolean isTie() {
        // if any empty space exists, no tie yet
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")) {
                    return false;
                }
            }
        }
        return true; // board is full and no wins
    }
}
