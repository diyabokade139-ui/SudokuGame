

import java.util.Random;

public class SudokuGenerator {

    private static final Random random = new Random();

    public static int[][] generate(String difficulty) {

        int[][] solution = new int[9][9];

        SudokuSolver.fillRandom(solution);

        int[][] puzzle = SudokuSolver.copyBoard(solution);

        int targetBlanks;

        switch (difficulty) {
            case "Medium":
                targetBlanks = 42;
                break;

            case "Hard":
                targetBlanks = 50;
                break;

            default:
                targetBlanks = 32;
        }

        int removed = 0;
        int attempts = 0;

        while (removed < targetBlanks && attempts < 300) {

            attempts++;

            int row = random.nextInt(9);
            int col = random.nextInt(9);

            if (puzzle[row][col] == 0) {
                continue;
            }

            int oldValue = puzzle[row][col];

            puzzle[row][col] = 0;

            int[][] test = SudokuSolver.copyBoard(puzzle);

            if (SudokuSolver.countSolutions(test) == 1) {
                removed++;
            } else {
                puzzle[row][col] = oldValue;
            }
        }

        return puzzle;
    }
}

