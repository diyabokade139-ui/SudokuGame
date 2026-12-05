# 🎮 Sudoku Master – Java Desktop Game

A modern, interactive Sudoku game built using **Java and Swing**, featuring a beautiful dark-mode interface, multiple difficulty levels, a built-in timer, mistake tracking, hints, and a persistent best-score system.

Challenge your logical thinking, improve your problem-solving skills, and beat your personal best!

---

## ✨ Features

- 🎨 **Modern Dark UI** – Attractive dark-mode interface with colorful elements.
- 🧩 **Interactive 9×9 Sudoku Board** – Play Sudoku directly on your desktop.
- 🎯 **Three Difficulty Levels** – Easy, Medium, and Hard.
- ⏱️ **Game Timer** – Tracks your completion time.
- 🏆 **Best Score System** – Saves your fastest completion time separately for each difficulty.
- ❌ **Mistake Tracking** – Tracks incorrect entries with a 3-mistake limit.
- 💡 **Hint System** – Get assistance when you need it.
- ✅ **Check Solution** – Verify your entered numbers.
- 🔄 **Reset Game** – Restart the current puzzle.
- ⏸️ **Pause and Resume** – Control your game session.
- ⚡ **Auto Solver** – Automatically completes the Sudoku puzzle.
- 🎉 **Victory Notification** – Get notified when you successfully complete a puzzle.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Desktop graphical interface |
| AWT | Layouts, colours and UI components |
| Java Preferences API | Persistent best-score storage |
| Backtracking | Sudoku solving algorithm |
| Arrays | Sudoku board representation |
| Recursion | Solving Sudoku puzzles |

## 🧠 DSA Concepts Implemented

This project helps demonstrate important Data Structures and Algorithms concepts:

1. **2D Arrays:** Representing the 9×9 Sudoku grid.
2. **Recursion:** Exploring possible number placements.
3. **Backtracking:** Finding valid Sudoku solutions.
4. **Constraint Checking:** Validating rows, columns and 3×3 boxes.
5. **Algorithmic Problem Solving:** Generating and solving Sudoku puzzles.

## 📂 Project Structure

```text
SudokuGame/
│
├── src/
│   ├── Main.java
│   ├── SudokuFrame.java
│   ├── SudokuBoard.java
│   ├── SudokuSolver.java
│   ├── SudokuGenerator.java
│   └── GameTimer.java
│
├── out/
│
└── README.md
```

## 💻 Installation and Setup

### Prerequisites

- Java JDK 17 or later
- Visual Studio Code
- Java Extension Pack for VS Code

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the downloaded SudokuGame folder in Visual Studio Code.

### Step 3: Compile the Project

Open the VS Code terminal and execute:

```bash
javac -d out src/*.java
```

### Step 4: Run the Game

```bash
java -cp out Main
```

Enjoy playing Sudoku Master!

## 🎮 How to Play

1. Launch the Sudoku Master application.
2. Select your preferred difficulty level.
3. Click an empty cell on the Sudoku board.
4. Choose a number from 1 to 9.
5. Complete the grid following Sudoku rules.
6. Use Hint or Check whenever needed.
7. Complete the puzzle to save your best time.
8. Try to beat your previous record!

### 🏆 Best Score System

Best completion times are stored separately for:

- Easy
- Medium
- Hard

The application uses Java Preferences API to retain your records locally, even after restarting the application.

## 🚀 Future Improvements

- Player statistics dashboard.
- Daily Sudoku challenges.
- Pencil marks and notes.
- Sound effects and animations.
- Multiple Sudoku themes.
- Save and resume unfinished games.
- Global leaderboard.
- Windows executable application.

## 🎯 Project Objective

The main objective of this project is to understand and implement Java programming, Data Structures and Algorithms, recursion, backtracking, and GUI development through an interactive desktop gaming application.

## 👩‍💻 Developer

**Diya Manoj Bokade**

B.Tech – Computer Science and Engineering

### ⭐ Support

If you like this project, consider giving the repository a star on GitHub!

---

**Built with Java | Powered by Logic | Designed for Fun** 🧩
