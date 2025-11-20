import java.util.*;

public class Snake {
    private Queue<Node> body = new LinkedList<>();
    private Stack<Node> history = new Stack<>();
    private GameBoard board;

    private int score = 0;
    private int moves = 0;

    public Snake(GameBoard board) {
        this.board = board;
        body.add(new Node(0, 0));
        board.getBoard()[0][0] = 'H';   // head
        board.generateFood();
    }

    public int getScore() {
        return score;
    }

    public Queue<Node> getBody() {
        return body;
    }

    public Stack<Node> getHistory() {
        return history;
    }

    public boolean move(int row, int col) {
        char[][] b = board.getBoard();

        // apply wrap-around
        if (row < 0) row = b.length - 1;
        if (row >= b.length) row = 0;
        if (col < 0) col = b[0].length - 1;
        if (col >= b[0].length) col = 0;

        history.push(new Node(row, col));  // store move history

        // collision check
        if (b[row][col] == 'X') {
            System.out.println("Hit obstacle! Game Over!");
            return false;
        }

        // food eating
        if (b[row][col] == 'F') {
            score++;
            System.out.println("Food eaten! Score: " + score);
            body.add(new Node(row, col)); // grow
            board.generateFood();
        } else {
            // normal move
            body.add(new Node(row, col));
            Node tail = body.poll();
            b[tail.getRow()][tail.getColumn()] = '\0';
        }

        // update board
        for (Node node : body)
            b[node.getRow()][node.getColumn()] = '*';

        Node head = body.peek();
        b[head.getRow()][head.getColumn()] = 'H';

        moves++;
        if (moves % 5 == 0) {
            board.generateObstacle();
            System.out.println("New obstacle added!");
        }

        return true;
    }

    public void undo() {
        if (!history.isEmpty()) {
            Node prev = history.pop();
            move(prev.getRow(), prev.getColumn());
        }
    }
}
