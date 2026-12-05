

import java.util.*;

public class SudokuSolver {

    public static boolean isSafe(int[][] board,
                                 int row, int col, int num) {

        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num ||
                board[i][col] == num) {
                return false;
            }
        }

        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;

        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (board[i][j] == num) {
                    return false;
                }
            }
        }

        return true;
    }

    public static boolean solve(int[][] board) {

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                if (board[r][c] == 0) {

                    for (int n = 1; n <= 9; n++) {

                        if (isSafe(board, r, c, n)) {

                            board[r][c] = n;

                            if (solve(board)) {
                                return true;
                            }

                            board[r][c] = 0;
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    public static boolean fillRandom(int[][] board) {

        int row = -1;
        int col = -1;
        boolean found = false;

        for (int r = 0; r < 9 && !found; r++) {
            for (int c = 0; c < 9; c++) {

                if (board[r][c] == 0) {
                    row = r;
                    col = c;
                    found = true;
                    break;
                }
            }
        }

        if (!found) return true;

        List<Integer> nums = new ArrayList<>();

        for (int n = 1; n <= 9; n++) {
            nums.add(n);
        }

        Collections.shuffle(nums);

        for (int n : nums) {

            if (isSafe(board, row, col, n)) {

                board[row][col] = n;

                if (fillRandom(board)) {
                    return true;
                }

                board[row][col] = 0;
            }
        }

        return false;
    }

    public static int[][] copyBoard(int[][] original) {

        int[][] copy = new int[9][9];

        for (int i = 0; i < 9; i++) {
            copy[i] = original[i].clone();
        }

        return copy;
    }

    // Count solutions, stopping at two.
    // Useful for checking puzzle uniqueness.

    public static int countSolutions(int[][] board) {

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                if (board[r][c] == 0) {

                    int count = 0;

                    for (int n = 1; n <= 9; n++) {

                        if (isSafe(board, r, c, n)) {

                            board[r][c] = n;

                            count += countSolutions(board);

                            board[r][c] = 0;

                            if (count >= 2) {
                                return 2;
                            }
                        }
                    }

                    return count;
                }
            }
        }

        return 1;
    }
}
