import java.util.*;

public class NQueens {

    int N;

    int board[][];

    // Constructor
    NQueens(int n) {

        N = n;

        board = new int[N][N];
    }

    // Check Safe Position
    boolean isSafe(int row, int col) {

        // Check left side of row
        for (int i = 0; i < col; i++) {

            if (board[row][i] == 1) {

                return false;
            }
        }

        // Check upper diagonal
        for (int i = row, j = col;
             i >= 0 && j >= 0;
             i--, j--) {

            if (board[i][j] == 1) {

                return false;
            }
        }

        // Check lower diagonal
        for (int i = row, j = col;
             i < N && j >= 0;
             i++, j--) {

            if (board[i][j] == 1) {

                return false;
            }
        }

        return true;
    }

    // Solve Using Backtracking
    boolean solveQueens(int col) {

        // Base Condition
        if (col >= N) {

            return true;
        }

        // Try every row
        for (int i = 0; i < N; i++) {

            // Check safe position
            if (isSafe(i, col)) {

                board[i][col] = 1;

                // Recursive call
                if (solveQueens(col + 1)) {

                    return true;
                }

                // Backtracking
                board[i][col] = 0;
            }
        }

        return false;
    }

    // Display Board
    void printBoard() {

        System.out.println("\nSolution:\n");

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < N; j++) {

                if (board[i][j] == 1) {

                    System.out.print("Q ");
                }
                else {

                    System.out.print(". ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");

        int n = sc.nextInt();

        NQueens q = new NQueens(n);

        if (q.solveQueens(0)) {

            q.printBoard();
        }
        else {

            System.out.println("No Solution Exists");
        }

        sc.close();
    }
}