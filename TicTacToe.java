import java.util.Scanner;

public class TicTacToe {
    static final char PLAYER = 'X';
    static final char AI = 'O';
    static final char EMPTY = ' ';

    static char[][] board;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Tic-Tac-Toe!");
        System.out.println("You are X. The computer is O.");

        while (true) {
            board = new char[][]{
                {EMPTY, EMPTY, EMPTY},
                {EMPTY, EMPTY, EMPTY},
                {EMPTY, EMPTY, EMPTY}
            };

            boolean gameEnded = false;
            while (!gameEnded) {
                printBoard();

                // Player move
                int row, col;
                while (true) {
                    System.out.print("Enter your move (row and column: 1 1 for top-left): ");
                    String input1 = scanner.next();
                    String input2 = scanner.next();
                    try {
                        row = Integer.parseInt(input1) - 1;
                        col = Integer.parseInt(input2) - 1;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Please enter two numbers (e.g. 1 2).");
                        continue;
                    }
                    if (isValidMove(row, col)) {
                        board[row][col] = PLAYER;
                        break;
                    } else {
                        System.out.println("Invalid move! Cell is out of range or already taken. Try again.");
                    }
                }

                if (checkWin(PLAYER)) {
                    printBoard();
                    System.out.println("You win!");
                    gameEnded = true;
                } else if (isBoardFull()) {
                    printBoard();
                    System.out.println("It's a draw!");
                    gameEnded = true;
                } else {
                    // AI move
                    System.out.println("Computer is thinking...");
                    int[] bestMove = getBestMove();
                    board[bestMove[0]][bestMove[1]] = AI;

                    if (checkWin(AI)) {
                        printBoard();
                        System.out.println("Computer wins!");
                        gameEnded = true;
                    } else if (isBoardFull()) {
                        printBoard();
                        System.out.println("It's a draw!");
                        gameEnded = true;
                    }
                }
            }

            // Play again prompt
            System.out.print("Play again? (y/n): ");
            String again = scanner.next().trim().toLowerCase();
            if (!again.equals("y")) {
                System.out.println("Thanks for playing. Goodbye!");
                break;
            }
        }

        scanner.close();
    }

    // --- Minimax ---

    static int[] getBestMove() {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = {-1, -1};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == EMPTY) {
                    board[i][j] = AI;
                    int score = minimax(false, 0);
                    board[i][j] = EMPTY;
                    if (score > bestScore) {
                        bestScore = score;
                        bestMove[0] = i;
                        bestMove[1] = j;
                    }
                }
            }
        }
        return bestMove;
    }

    static int minimax(boolean isMaximizing, int depth) {
        if (checkWin(AI))     return 10 - depth;
        if (checkWin(PLAYER)) return depth - 10;
        if (isBoardFull())    return 0;

        if (isMaximizing) {
            int best = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (board[i][j] == EMPTY) {
                        board[i][j] = AI;
                        best = Math.max(best, minimax(false, depth + 1));
                        board[i][j] = EMPTY;
                    }
            return best;
        } else {
            int best = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++)
                for (int j = 0; j < 3; j++)
                    if (board[i][j] == EMPTY) {
                        board[i][j] = PLAYER;
                        best = Math.min(best, minimax(true, depth + 1));
                        board[i][j] = EMPTY;
                    }
            return best;
        }
    }

    // --- Board helpers ---

    static void printBoard() {
        System.out.println("-------------");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println("\n-------------");
        }
    }

    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == EMPTY;
    }

    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == EMPTY)
                    return false;
        return true;
    }

    static boolean checkWin(char player) {
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }
        return (board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
               (board[0][2] == player && board[1][1] == player && board[2][0] == player);
    }
}
