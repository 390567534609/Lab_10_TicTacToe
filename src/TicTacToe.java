import java.util.Scanner;
public class TicTacToe {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String[][] board = new String[ROWS][COLS];
    private static String currentPlayer = "X";
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        boolean playing = true;
        while (playing) {
            clearBoard();
            currentPlayer = "X";
            int moveCount = 0;
            boolean finished = false;
            while (!finished) {
                display();
                System.out.println("Player " + currentPlayer + "'s turn.");
                int rowMove = SafeInput.getRangedInt(console, "Enter which row to play", 1, 3) - 1;
                int colMove = SafeInput.getRangedInt(console, "Enter column to play", 1, 3) - 1;
                while (!isValidMove(rowMove, colMove)) {
                    System.out.println("Invalid move that spot is taken (use ur head man).");
                    rowMove = SafeInput.getRangedInt(console, "Enter which row to play", 1, 3) - 1;
                    colMove = SafeInput.getRangedInt(console, "Enter which column to play", 1, 3) - 1;
                }
                board[rowMove][colMove] = currentPlayer;
                moveCount++;
                if (moveCount >= 5) {
                    if (isWin(currentPlayer)) {
                        display();
                        System.out.println("Player " + currentPlayer + " wins(Ur just better)!");
                        finished = true;
                    } else if (moveCount == 9 || isTie()) {
                        display();
                        System.out.println("It's a tie!");
                        finished = true;
                    }
                }
                if (!finished) {
                    currentPlayer = (currentPlayer.equals("X")) ? "O" : "X";
                }
            }
            playing = SafeInput.getYNConfirm(console, "Play again?");
        }
    }
    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }
    private static void display() {
        for (int r = 0; r < ROWS; r++) {
            System.out.print("| ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c] + " | ");
            }
            System.out.println();
        }
    }
    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }
    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }
    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            if (board[r][0].equals(player) && board[r][1].equals(player) && board[r][2].equals(player)) {
                return true;
            }
        }
        return false;
    }
    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c].equals(player) && board[1][c].equals(player) && board[2][c].equals(player)) {
                return true;
            }
        }
        return false;
    }
    private static boolean isDiagonalWin(String player) {
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) return true;
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) return true;
        return false;
    }
    private static boolean isTie() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (board[r][c].equals(" ")) return false;
            }
        }
        return true;
    }
}
