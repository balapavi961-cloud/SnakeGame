import java.util.Scanner;

public class GameController {

    public void startGame() {
        GameBoard board = new GameBoard(6, 6);
        Snake snake = new Snake(board);
        Scanner sc = new Scanner(System.in);

        int row = 0, col = 0;

        while (true) {
            board.printBoard();
            System.out.print("Move (U/D/L/R) or Undo(Z): ");
            char ch = sc.next().charAt(0);

            switch (ch) {
                case 'U': row--; break;
                case 'D': row++; break;
                case 'L': col--; break;
                case 'R': col++; break;
                case 'Z':
                    snake.undo();
                    continue;
                default:
                    System.out.println("Invalid input");
                    continue;
            }

            if (!snake.move(row, col)) {
                System.out.println("Final Score: " + snake.getScore());
                break;
            }
        }
    }
}
