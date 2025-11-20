import java.util.*;

public class GameBoard {
    private char[][] board;
    private Random rand = new Random();

    public GameBoard(int rows, int cols) {
        this.board = new char[rows][cols];
        placeInitialObstacles();
    }

    public char[][] getBoard() {
        return board;
    }

    public void placeInitialObstacles() {
        board[1][0] = 'X';
        board[2][2] = 'X';
        board[3][4] = 'X';
        board[5][2] = 'X';
    }

    public void generateFood() {
        while (true) {
            int r = rand.nextInt(board.length);
            int c = rand.nextInt(board[0].length);
            if (board[r][c] == '\0') {
                board[r][c] = 'F';
                break;
            }
        }
    }

    public void generateObstacle() {
        while (true) {
            int r = rand.nextInt(board.length);
            int c = rand.nextInt(board[0].length);

            if (board[r][c] == '\0') {
                board[r][c] = 'X';
                break;
            }
        }
    }

    public void printBoard() {
        for (char[] rows : board) {
            for (char c : rows)
                System.out.print((c == '\0' ? '-' : c) + " ");
            System.out.println();
        }
    }
}
