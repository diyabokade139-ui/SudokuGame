


import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.text.*;
import java.awt.*;

public class SudokuBoard extends JPanel {

    private final JTextField[][] cells =
        new JTextField[9][9];

    private final boolean[][] fixed =
        new boolean[9][9];

    private final boolean[][] incorrect =
        new boolean[9][9];

    private int selectedRow = -1;
    private int selectedCol = -1;

    private final Color fixedColor =
        new Color(38, 55, 78);

    private final Color emptyColor =
        new Color(23, 35, 53);

    private final Color selectedColor =
        new Color(37, 99, 160);

    private final Color relatedColor =
        new Color(35, 54, 78);

    private final Color errorColor =
        new Color(110, 38, 48);

    private final Color gridColor =
        new Color(96, 120, 155);

    public SudokuBoard() {

        setLayout(new GridLayout(9, 9, 0, 0));
        setBackground(gridColor);

        setPreferredSize(new Dimension(450, 450));
        setMinimumSize(new Dimension(450, 450));
        setMaximumSize(new Dimension(450, 450));

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                final int row = r;
                final int col = c;

                JTextField cell = new JTextField();

                cell.setHorizontalAlignment(
                    JTextField.CENTER
                );

                cell.setFont(
                    new Font("Segoe UI", Font.BOLD, 20)
                );

                cell.setBackground(emptyColor);
                cell.setForeground(Color.WHITE);
                cell.setCaretColor(Color.WHITE);

                cell.setMargin(new Insets(0, 0, 0, 0));

                ((AbstractDocument) cell.getDocument())
                    .setDocumentFilter(new NumberFilter());

                int top = r % 3 == 0 ? 3 : 1;
                int left = c % 3 == 0 ? 3 : 1;
                int bottom = r == 8 ? 3 : 1;
                int right = c == 8 ? 3 : 1;

                cell.setBorder(new MatteBorder(
                    top, left, bottom, right, gridColor
                ));

                cell.addFocusListener(
                    new java.awt.event.FocusAdapter() {

                        @Override
                        public void focusGained(
                            java.awt.event.FocusEvent e) {

                            selectedRow = row;
                            selectedCol = col;

                            refreshHighlights();
                        }
                    }
                );

                cell.addMouseListener(
                    new java.awt.event.MouseAdapter() {

                        @Override
                        public void mousePressed(
                            java.awt.event.MouseEvent e) {

                            selectedRow = row;
                            selectedCol = col;

                            refreshHighlights();
                        }
                    }
                );

                cells[r][c] = cell;

                add(cell);
            }
        }
    }

    public void setPuzzle(int[][] puzzle) {

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                int value = puzzle[r][c];

                fixed[r][c] = value != 0;
                incorrect[r][c] = false;

                cells[r][c].setText(
                    value == 0 ? "" : String.valueOf(value)
                );

                cells[r][c].setEditable(!fixed[r][c]);
            }
        }

        selectedRow = -1;
        selectedCol = -1;

        refreshHighlights();
    }

    public int[][] getValues() {

        int[][] values = new int[9][9];

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                String value =
                    cells[r][c].getText().trim();

                values[r][c] = value.isEmpty()
                    ? 0 : Integer.parseInt(value);
            }
        }

        return values;
    }

    public void setSelectedNumber(int number) {

        if (selectedRow == -1 || selectedCol == -1) {
            return;
        }

        if (fixed[selectedRow][selectedCol]) {
            return;
        }

        cells[selectedRow][selectedCol].setText(
            number == 0 ? "" : String.valueOf(number)
        );

        incorrect[selectedRow][selectedCol] = false;

        refreshHighlights();
    }

    public void setSelectedNumberFromHint(
        int row, int col, int number) {

        if (fixed[row][col]) return;

        selectedRow = row;
        selectedCol = col;

        cells[row][col].setText(
            String.valueOf(number)
        );

        incorrect[row][col] = false;

        refreshHighlights();
    }

    public void markErrors(int[][] solution) {

        int[][] values = getValues();

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                incorrect[r][c] =
                    !fixed[r][c] &&
                    values[r][c] != 0 &&
                    values[r][c] != solution[r][c];
            }
        }

        refreshHighlights();
    }

    public void showSolution(int[][] solution) {

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                cells[r][c].setText(
                    String.valueOf(solution[r][c])
                );

                cells[r][c].setEditable(false);

                fixed[r][c] = true;
                incorrect[r][c] = false;
            }
        }

        refreshHighlights();
    }

    private void refreshHighlights() {

        for (int r = 0; r < 9; r++) {

            for (int c = 0; c < 9; c++) {

                Color bg = fixed[r][c]
                    ? fixedColor : emptyColor;

                if (selectedRow >= 0) {

                    boolean related =
                        r == selectedRow ||
                        c == selectedCol ||
                        (r / 3 == selectedRow / 3 &&
                         c / 3 == selectedCol / 3);

                    if (related) {
                        bg = relatedColor;
                    }
                }

                if (incorrect[r][c]) {
                    bg = errorColor;
                }

                if (r == selectedRow && c == selectedCol) {
                    bg = selectedColor;
                }

                cells[r][c].setBackground(bg);

                cells[r][c].setForeground(
                    incorrect[r][c]
                        ? new Color(255, 170, 170)
                        : fixed[r][c]
                            ? new Color(196, 181, 253)
                            : new Color(241, 245, 249)
                );
            }
        }

        repaint();
    }

    public static class NumberFilter
        extends DocumentFilter {

        @Override
        public void insertString(
            FilterBypass fb,
            int offset,
            String text,
            AttributeSet attr
        ) throws BadLocationException {

            replace(fb, offset, 0, text, attr);
        }

        @Override
        public void replace(
            FilterBypass fb,
            int offset,
            int length,
            String text,
            AttributeSet attrs
        ) throws BadLocationException {

            if (text == null) return;

            String current = fb.getDocument().getText(
                0, fb.getDocument().getLength()
            );

            String updated =
                current.substring(0, offset) +
                text +
                current.substring(offset + length);

            if (updated.isEmpty() ||
                updated.matches("[1-9]")) {

                fb.replace(offset, length, text, attrs);
            }
        }
    }
}
