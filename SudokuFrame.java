



import javax.swing.*;
import java.awt.*;
import java.util.prefs.Preferences;

public class SudokuFrame extends JFrame {

    private SudokuBoard board;
    private GameTimer gameTimer;

    private JComboBox<String> difficulty;

    private JLabel mistakesLabel;
    private JLabel bestScoreLabel;
    private JLabel statusLabel;

    private int[][] originalPuzzle;
    private int[][] solution;

    private int mistakes = 0;

    private boolean paused = false;
    private boolean gameFinished = false;

    // Permanent local score storage
    private final Preferences preferences =
        Preferences.userNodeForPackage(SudokuFrame.class);

    // Dark theme colours
    private final Color background =
        new Color(17, 24, 39);

    private final Color panelColor =
        new Color(30, 41, 59);

    private final Color blue =
        new Color(59, 130, 246);

    private final Color purple =
        new Color(124, 88, 220);

    private final Color white =
        new Color(248, 250, 252);

    private final Color muted =
        new Color(156, 163, 175);


    // CONSTRUCTOR

    public SudokuFrame() {

        setTitle("Sudoku Master");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(850, 950);

        setMinimumSize(new Dimension(750, 900));

        setLocationRelativeTo(null);

        getContentPane().setBackground(background);

        setLayout(new BorderLayout(10, 10));

        createHeader();
        createGame();
        createControls();

        startNewGame();

        setVisible(true);
    }


    // HEADER

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(background);

        header.setBorder(
            BorderFactory.createEmptyBorder(
                20, 25, 10, 25
            )
        );

        JLabel title = new JLabel("SUDOKU MASTER");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        title.setForeground(white);

        JLabel subtitle = new JLabel(
            "Train your brain. Think logically."
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        subtitle.setForeground(muted);

        JPanel text = new JPanel();

        text.setBackground(background);

        text.setLayout(
            new BoxLayout(text, BoxLayout.Y_AXIS)
        );

        text.add(title);
        text.add(Box.createVerticalStrut(5));
        text.add(subtitle);

        header.add(text, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);
    }


    // GAME INFORMATION AND BOARD

    private void createGame() {

        JPanel center = new JPanel(
            new BorderLayout(10, 15)
        );

        center.setBackground(background);

        center.setBorder(
            BorderFactory.createEmptyBorder(
                0, 20, 5, 20
            )
        );

        // Four information panels

        JPanel info = new JPanel(
            new GridLayout(1, 4, 8, 0)
        );

        info.setBackground(background);

        gameTimer = new GameTimer();

        mistakesLabel = new JLabel("0 / 3");

        bestScoreLabel = new JLabel("--:--");

        difficulty = new JComboBox<>(
            new String[]{"Easy", "Medium", "Hard"}
        );

        difficulty.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
        );

        difficulty.setBackground(panelColor);

        difficulty.setForeground(white);

        difficulty.setFocusable(false);

        difficulty.setRenderer(
            new DefaultListCellRenderer() {

                @Override
                public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean selected,
                    boolean focus
                ) {

                    JLabel label = (JLabel)
                        super.getListCellRendererComponent(
                            list,
                            value,
                            index,
                            selected,
                            focus
                        );

                    label.setOpaque(true);

                    label.setBackground(
                        selected ? blue : panelColor
                    );

                    label.setForeground(white);

                    label.setBorder(
                        BorderFactory.createEmptyBorder(
                            5, 8, 5, 8
                        )
                    );

                    return label;
                }
            }
        );

        // Update best score when level changes

        difficulty.addActionListener(e -> {
            updateBestScoreLabel();
        });

        info.add(
            createInfoPanel("TIME", gameTimer.getLabel())
        );

        info.add(
            createInfoPanel("MISTAKES", mistakesLabel)
        );

        info.add(
            createInfoPanel("LEVEL", difficulty)
        );

        info.add(
            createInfoPanel("BEST TIME", bestScoreLabel)
        );

        updateBestScoreLabel();

        // Sudoku board

        board = new SudokuBoard();

        JPanel boardHolder = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 0, 0)
        );

        boardHolder.setBackground(background);

        boardHolder.setPreferredSize(
            new Dimension(500, 470)
        );

        boardHolder.add(board);

        center.add(info, BorderLayout.NORTH);

        center.add(boardHolder, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);
    }


    // INFORMATION PANEL

    private JPanel createInfoPanel(
        String heading,
        JComponent value
    ) {

        JPanel panel = new JPanel();

        panel.setBackground(panelColor);

        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(51, 65, 85)
                ),

                BorderFactory.createEmptyBorder(
                    10, 8, 10, 8
                )
            )
        );

        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel(heading);

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 11)
        );

        title.setForeground(muted);

        if (value instanceof JLabel) {

            value.setFont(
                new Font("Segoe UI", Font.BOLD, 20)
            );

            value.setForeground(
                new Color(96, 165, 250)
            );
        }

        panel.add(title);

        panel.add(Box.createVerticalStrut(7));

        panel.add(value);

        return panel;
    }


    // BUTTONS AND NUMBER PAD

    private void createControls() {

        JPanel bottom = new JPanel();

        bottom.setBackground(background);

        bottom.setLayout(
            new BoxLayout(bottom, BoxLayout.Y_AXIS)
        );

        bottom.setBorder(
            BorderFactory.createEmptyBorder(
                5, 25, 15, 25
            )
        );

        // Number pad heading

        JLabel numberTitle = new JLabel(
            "CHOOSE A NUMBER"
        );

        numberTitle.setForeground(muted);

        numberTitle.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        numberTitle.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        // Number buttons

        JPanel numbers = new JPanel(
            new GridLayout(1, 9, 5, 0)
        );

        numbers.setBackground(background);

        for (int i = 1; i <= 9; i++) {

            final int number = i;

            JButton button = createButton(
                String.valueOf(i),
                panelColor,
                blue
            );

            button.addActionListener(e -> {

                if (!paused && !gameFinished) {

                    board.setSelectedNumber(number);

                    checkWin();
                }
            });

            numbers.add(button);
        }

        // Erase button

        JButton erase = createButton(
            "Erase",
            new Color(127, 29, 29),
            white
        );

        erase.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        erase.addActionListener(e -> {

            if (!paused && !gameFinished) {

                board.setSelectedNumber(0);
            }
        });

        // Action buttons

        JPanel actions = new JPanel(
            new GridLayout(2, 3, 10, 8)
        );

        actions.setBackground(background);

        JButton newGame = createButton(
            "New Game", blue, white
        );

        JButton check = createButton(
            "Check", purple, white
        );

        JButton hint = createButton(
            "Hint",
            new Color(13, 120, 105),
            white
        );

        JButton solve = createButton(
            "Solve",
            new Color(71, 85, 105),
            white
        );

        JButton reset = createButton(
            "Reset",
            new Color(71, 85, 105),
            white
        );

        JButton pauseButton = createButton(
            "Pause",
            new Color(71, 85, 105),
            white
        );

        newGame.addActionListener(e -> startNewGame());

        check.addActionListener(e -> checkBoard());

        hint.addActionListener(e -> giveHint());

        solve.addActionListener(e -> solveBoard());

        reset.addActionListener(e -> resetGame());

        pauseButton.addActionListener(e -> {

            if (gameFinished) return;

            paused = !paused;

            if (paused) {

                gameTimer.pause();

                pauseButton.setText("Resume");

            } else {

                gameTimer.start();

                pauseButton.setText("Pause");
            }
        });

        actions.add(newGame);
        actions.add(check);
        actions.add(hint);
        actions.add(solve);
        actions.add(reset);
        actions.add(pauseButton);

        // Status

        statusLabel = new JLabel(
            "Select an empty cell and choose a number."
        );

        statusLabel.setForeground(muted);

        statusLabel.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );

        statusLabel.setAlignmentX(
            Component.CENTER_ALIGNMENT
        );

        bottom.add(numberTitle);

        bottom.add(Box.createVerticalStrut(8));

        bottom.add(numbers);

        bottom.add(Box.createVerticalStrut(8));

        bottom.add(erase);

        bottom.add(Box.createVerticalStrut(10));

        bottom.add(actions);

        bottom.add(Box.createVerticalStrut(8));

        bottom.add(statusLabel);

        add(bottom, BorderLayout.SOUTH);
    }


    // BUTTON DESIGN

    private JButton createButton(
        String name,
        Color bg,
        Color fg
    ) {

        JButton button = new JButton(name);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
        );

        button.setBackground(bg);

        button.setForeground(fg);

        button.setOpaque(true);

        button.setContentAreaFilled(true);

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
            BorderFactory.createEmptyBorder(
                12, 8, 12, 8
            )
        );

        return button;
    }


    // START NEW GAME

    private void startNewGame() {

        gameTimer.pause();

        gameTimer.reset();

        mistakes = 0;

        paused = false;

        gameFinished = false;

        mistakesLabel.setText("0 / 3");

        int[][] puzzle = SudokuGenerator.generate(
            (String) difficulty.getSelectedItem()
        );

        originalPuzzle =
            SudokuSolver.copyBoard(puzzle);

        solution =
            SudokuSolver.copyBoard(puzzle);

        if (!SudokuSolver.solve(solution)) {

            JOptionPane.showMessageDialog(
                this,
                "Could not generate puzzle."
            );

            return;
        }

        board.setPuzzle(originalPuzzle);

        updateBestScoreLabel();

        statusLabel.setText(
            "New puzzle started. Good luck!"
        );

        gameTimer.start();
    }


    // CHECK ANSWERS

    private void checkBoard() {

        if (paused || gameFinished) return;

        int[][] values = board.getValues();

        boolean hasEmpty = false;

        boolean hasWrong = false;

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                if (values[r][c] == 0) {
                    hasEmpty = true;
                }

                if (values[r][c] != 0 &&
                    values[r][c] != solution[r][c]) {

                    hasWrong = true;
                }
            }
        }

        board.markErrors(solution);

        if (hasWrong) {

            mistakes++;

            mistakesLabel.setText(
                mistakes + " / 3"
            );

            statusLabel.setText(
                "Incorrect entries detected!"
            );

            if (mistakes >= 3) {

                gameTimer.pause();

                gameFinished = true;

                JOptionPane.showMessageDialog(
                    this,
                    "You reached 3 mistakes. Start a new game!",
                    "Game Over",
                    JOptionPane.WARNING_MESSAGE
                );
            }

            return;
        }

        if (hasEmpty) {

            statusLabel.setText(
                "All entered numbers are correct so far!"
            );

        } else {

            winGame();
        }
    }


    // HINT

    private void giveHint() {

        if (paused || gameFinished) return;

        int[][] values = board.getValues();

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                if (values[r][c] == 0) {

                    board.setSelectedNumberFromHint(
                        r, c, solution[r][c]
                    );

                    statusLabel.setText("Hint used!");

                    checkWin();

                    return;
                }
            }
        }

        statusLabel.setText(
            "No empty cells left."
        );
    }


    // SOLVE PUZZLE

    private void solveBoard() {

        if (gameFinished) return;

        board.showSolution(solution);

        gameTimer.pause();

        gameFinished = true;

        paused = false;

        statusLabel.setText(
            "Puzzle solved automatically!"
        );

        JOptionPane.showMessageDialog(
            this,
            "Sudoku solution completed!",
            "Solved",
            JOptionPane.INFORMATION_MESSAGE
        );
    }


    // RESET PUZZLE

    private void resetGame() {

        gameTimer.pause();

        gameTimer.reset();

        mistakes = 0;

        paused = false;

        gameFinished = false;

        mistakesLabel.setText("0 / 3");

        board.setPuzzle(originalPuzzle);

        statusLabel.setText("Puzzle reset.");

        gameTimer.start();
    }


    // CHECK WIN

    private void checkWin() {

        if (gameFinished) return;

        int[][] values = board.getValues();

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                if (values[r][c] != solution[r][c]) {

                    return;
                }
            }
        }

        winGame();
    }


    // FORMAT TIME

    private String formatTime(int seconds) {

        int minutes = seconds / 60;

        int remaining = seconds % 60;

        return String.format(
            "%02d:%02d",
            minutes,
            remaining
        );
    }


    // GET BEST SCORE KEY

    private String getBestScoreKey() {

        String level =
            (String) difficulty.getSelectedItem();

        return "best_" +
            level.toLowerCase() +
            "_seconds";
    }


    // UPDATE BEST SCORE DISPLAY

    private void updateBestScoreLabel() {

        if (bestScoreLabel == null ||
            difficulty == null) {

            return;
        }

        int best = preferences.getInt(
            getBestScoreKey(),
            -1
        );

        if (best == -1) {

            bestScoreLabel.setText("--:--");

        } else {

            bestScoreLabel.setText(
                formatTime(best)
            );
        }

        bestScoreLabel.setForeground(
            new Color(167, 139, 250)
        );
    }


    // SAVE BEST SCORE AND WIN

    private void winGame() {

        if (gameFinished) return;

        gameFinished = true;

        gameTimer.pause();

        int currentTime = gameTimer.getSeconds();

        String key = getBestScoreKey();

        int previousBest = preferences.getInt(
            key,
            -1
        );

        boolean newRecord =
            previousBest == -1 ||
            currentTime < previousBest;

        if (newRecord) {

            preferences.putInt(
                key,
                currentTime
            );

            updateBestScoreLabel();
        }

        statusLabel.setText(
            "Congratulations! Sudoku completed!"
        );

        String message =
            "Congratulations! You solved Sudoku!\n\n" +
            "Your time: " + formatTime(currentTime) +
            "\nBest time: " +
            formatTime(
                preferences.getInt(key, currentTime)
            );

        if (newRecord) {

            message += "\n\nNEW PERSONAL RECORD!";
        }

        JOptionPane.showMessageDialog(
            this,
            message,
            newRecord ? "New Best Score!" : "YOU WIN!",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}
