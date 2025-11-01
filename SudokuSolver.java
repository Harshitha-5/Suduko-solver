// SudokuSolver.java - Implements the Backtracking Algorithm to solve a 9x9 Sudoku puzzle.

public class SudokuSolver {

    /**
     * Finds an empty cell on the board.
     * An empty cell is represented by the value 0.
     *
     * @param board The 9x9 Sudoku board.
     * @param row Array of size 1 to hold the row index of the empty cell.
     * @param col Array of size 1 to hold the column index of the empty cell.
     * @return true if an empty cell is found, false otherwise (board is full).
     */
    private boolean findEmptyLocation(int[][] board, int[] row, int[] col) {
        for (row[0] = 0; row[0] < 9; row[0]++) {
            for (col[0] = 0; col[0] < 9; col[0]++) {
                if (board[row[0]][col[0]] == 0) {
                    return true; // Found an empty cell
                }
            }
        }
        return false; // No empty cells left
    }

    /**
     * Checks if placing 'num' at board[row][col] is a safe and valid move according to Sudoku rules.
     *
     * @param board The 9x9 Sudoku board.
     * @param row The row index.
     * @param col The column index.
     * @param num The number (1-9) to check.
     * @return true if the move is valid, false otherwise.
     */
    private boolean isSafe(int[][] board, int row, int col, int num) {
        // Check row: if 'num' is present in the current row
        for (int c = 0; c < 9; c++) {
            if (board[row][c] == num) {
                return false;
            }
        }

        // Check column: if 'num' is present in the current column
        for (int r = 0; r < 9; r++) {
            if (board[r][col] == num) {
                return false;
            }
        }

        // Check 3x3 box: if 'num' is present in the 3x3 subgrid
        int boxStartRow = row - row % 3;
        int boxStartCol = col - col % 3;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                if (board[boxStartRow + r][boxStartCol + c] == num) {
                    return false;
                }
            }
        }

        return true; // The move is safe
    }

    /**
     * The main recursive function to solve the Sudoku puzzle using Backtracking.
     *
     * @param board The 9x9 Sudoku board (will be modified in place).
     * @return true if a solution exists, false if no solution can be found from the current state.
     */
    public boolean solveSudoku(int[][] board) {
        int[] row = new int[1]; // Store row index
        int[] col = new int[1]; // Store column index

        // 1. If no empty cell is found, the puzzle is solved.
        if (!findEmptyLocation(board, row, col)) {
            return true;
        }

        int r = row[0];
        int c = col[0];

        // 2. Try placing numbers 1 through 9 in the empty cell.
        for (int num = 1; num <= 9; num++) {
            if (isSafe(board, r, c, num)) {
                // 3. Place the number (tentative assignment).
                board[r][c] = num;

                // 4. Recurse to solve the rest of the board.
                if (solveSudoku(board)) {
                    return true; // Solution found!
                }

                // 5. BACKTRACK: If the recursive call returns false, un-assign the number
                //    and try the next one.
                board[r][c] = 0;
            }
        }

        // 6. If no number (1-9) can be placed, this path is dead-end, so return false
        //    to trigger backtracking in the previous recursive call.
        return false;
    }

    // Helper function to print the solved board (for console testing)
    private static void printBoard(int[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                System.out.print(board[r][c] + (c % 3 == 2 && c != 8 ? " | " : " "));
            }
            System.out.println();
            if (r % 3 == 2 && r != 8) {
                System.out.println("---------------------");
            }
        }
    }

    // Main method for testing the solver logic
    public static void main(String[] args) {
        // Default puzzle (0 represents empty cells)
        int[][] puzzle = new int[][] {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        SudokuSolver solver = new SudokuSolver();

        System.out.println("--- Unsolved Sudoku ---");
        printBoard(puzzle);

        if (solver.solveSudoku(puzzle)) {
            System.out.println("\n--- Solved Sudoku (Backtracking Success) ---");
            printBoard(puzzle);
        } else {
            System.out.println("\nNo solution exists for the given Sudoku puzzle.");
        }
    }
}
