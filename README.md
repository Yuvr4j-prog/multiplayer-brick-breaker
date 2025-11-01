🧱 Multiplayer Brick Breaker Game (Java)

A two-player Brick Breaker game built in Java using Swing and AWT.
This interactive arcade-style game challenges two players to compete by breaking bricks, scoring points, and avoiding losing their balls.
The player with the higher score when all bricks are destroyed wins!

🎮 Features
👥 Two-player mode — both players play simultaneously on the same screen.
🧩 Dynamic brick map generated using MapGenerator.
💥 Two balls moving independently for each player.
🏆 Score tracking and winner announcement when the game ends.
🔁 Restart feature — press Enter to play again.
🎨 Custom colors and smooth animations for balls, paddles, and bricks.
⚙️ Technologies Used

Language: Java
Libraries: AWT, Swing
Concepts:
Object-Oriented Programming (OOP)
Event Handling
KeyListener & Timer (for animation)
Graphics and Collision Detection

📁 Project Structure
📦 Multiplayer-Brick-Breaker
 ┣ 📜 Main.java          # Entry point - sets up the JFrame and player names
 ┣ 📜 GamePlay.java      # Handles all gameplay logic, movement, and rendering
 ┣ 📜 MapGenerator.java  # Generates and draws the brick layout
 ┗ 📜 README.md          # Project documentation

🧩 How to Run
▶️ Using Command Line:

Clone the repository:

git clone https://github.com/yourusername/multiplayer-brick-breaker.git
cd multiplayer-brick-breaker


Compile all Java files:
javac *.java

Run the game:
java Main

▶️ Using an IDE (Eclipse / IntelliJ / VS Code):

Open the project folder in your IDE.
Ensure all .java files are in the same package or default directory.
Run Main.java.
Enter player names when prompted.

🕹️ Controls
Player	Move Left	Move Right
Player 1 (Green)	← (Left Arrow)	→ (Right Arrow)
Player 2 (Blue)	A	D

🟢 Both players control their own paddle and ball.
Break as many bricks as possible to score points!

🏁 Game Rules

Each player controls a paddle at the bottom.
Hitting a brick gives +2 points.
When all bricks are destroyed, or both balls fall below the paddle, the game ends.
The player with the higher score wins!
Press Enter to restart the game.

📦 Future Improvements

⚡ Introduce power-ups (speed boosts, paddle extensions).
🎵 Add background music and sound effects.
🕹️ Add levels and increasing difficulty.


👨‍💻 Author

Yuvraj Bundela
📧 yuuvrrajj@gmail.com
🌐 https://github.com/Yuvr4j-prog
