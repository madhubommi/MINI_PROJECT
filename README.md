# MINI_PROJECT
Snake Game in Java – A classic snake game built using Java with simple graphics and keyboard controls. The player controls a snake to collect food, grow in length, and avoid collisions with walls or itself.
# Snake Game 🐍

This project is a simple implementation of the classic **Snake Game** developed using **Java**. The game allows the player to control a snake that moves around the screen, eats food to grow longer, and must avoid colliding with the walls or itself.

## Features
- Classic snake movement using keyboard controls
- Random food generation
- Score tracking system
- Game over detection
- Increasing difficulty as the snake grows

## Technologies Used
- Java
- Java Swing / AWT (for GUI)
- Object-Oriented Programming concepts

## How to Run
1. Clone this repository.
2. Ensure you have Java (JDK 11 or later) installed.
3. Build and run from the command line:

   ```bash
   # compile
   javac -d out src/com/example/snake/*.java

   # run
   java -cp out com.example.snake.SnakeGame
   ```

   or import the `src` directory into any Java IDE (IntelliJ, Eclipse, NetBeans) and execute the `SnakeGame` class.

4. Use the arrow keys to control the snake.



## Game Controls
- Arrow Keys → Move the snake (Up, Down, Left, Right)

## Game Rules
- Eat food to increase the snake's length and score.
- Avoid hitting the walls.
- Avoid colliding with your own body.
- The game ends when the snake crashes.

## Project Structure
```
MINI_PROJECT/
├── README.md
└── src/
    └── com/example/snake/
        ├── SnakeGame.java   # main entry point
        └── GamePanel.java   # implements game logic & rendering
```

## Future Improvements
- Add levels and increasing speed
- Add sound effects
- Add high score storage
- Improve graphics

## Author
Madhu