# Number Guessing Game

A desktop-based Number Guessing Game developed using **Java Swing**. The application generates a random number between 1 and 100, and the player gets 10 attempts to guess the correct number.

## Features

- Random number generation between 1 and 100.
- User-friendly graphical interface.
- Hints to guide the player (greater or smaller).
- Maximum 10 attempts per game.
- Input validation for invalid numbers.
- Winning and losing notifications.
- New Game button to restart the game.

## Technologies Used

- Java
- Java Swing
- Java AWT
- Random Class
- Exception Handling

## Project Structure

```text
Number-Guessing-Game/
│
├── src/
│   └── pack/
│       └── game/
│           ├── NumberGuessingGame.java
│           └── NumberGuessingMainClass.java
│
├── .gitignore
└── README.md
```

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/HimanshuNim/Number-Guessing-Game.git
   ```

2. Open the project in IntelliJ IDEA.

3. Make sure Java JDK is installed.

4. Run `NumberGuessingMainClass.java`.

5. Start guessing!

## How to Play

1. The game generates a secret random number between 1 and 100.
2. Enter your guessed number in the input field.
3. Click the **Check** button.
4. Follow the hints:
   - **Number is Greater than this!** – Your guess is higher than the secret number.
   - **Number is Smaller than this!** – Your guess is lower than the secret number.
5. Guess correctly within 10 attempts to win.
6. Click **New Game** to start another round.

## Concepts Implemented

- Object-Oriented Programming (OOP)
- Inheritance using JFrame
- Java Swing GUI components
- Event Handling using ActionListener
- Lambda Expressions
- Exception Handling using try-catch
- Conditional Statements
- Random Number Generation

## Author

**Himanshu Nimrad**

GitHub: [@HimanshuNim](https://github.com/HimanshuNim)

---

If you find this project useful, feel free to explore the source code.
