import java.awt.*;
import java.awt.event.*;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePlay extends JPanel implements KeyListener, ActionListener {

    private boolean play = false;
    private int player1Score = 0;
    private int player2Score = 0;
    private int totalBricks = 60;

    private Timer timer;
    private int delay = 10;

    private int player1X = 310;
    private int player2X = 310;

    private int ball1PosX = 120;
    private int ball1PosY = 350;
    private int ball1XDir = -1;
    private int ball1YDir = -2;
    private float ball1Speed = 1.1f;

    private int ball2PosX = 250;
    private int ball2PosY = 350;
    private int ball2XDir = 1;
    private int ball2YDir = -2;
    private float ball2Speed = 1.1f;
    
    MapGenerator map = new MapGenerator(6, 10);

    private boolean moveRightP1 = false;
    private boolean moveLeftP1 = false;
    private boolean moveRightP2 = false;
    private boolean moveLeftP2 = false;

    private String player1Name;
    private String player2Name;

    public GamePlay(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
       
        addKeyListener(this);
        setFocusable(true);
        setFocusTraversalKeysEnabled(false);
        timer = new Timer(delay, this);
        timer.start();
    }

    @Override
    public void paint(Graphics g) {
        // Background
        g.setColor(new Color(210, 180, 140));
        g.fillRect(1, 1, 700, 600);

        // Bricks
        map.draw((Graphics2D) g);

        // Borders
        g.setColor(Color.blue);
        g.fillRect(0, 0, 3, 600);
        g.fillRect(0, 0, 700, 3);
        g.fillRect(700, 0, 3, 600);

        // Score Display
        g.setFont(new Font("serif", Font.BOLD, 25));

        g.setColor(Color.green); // color for player 1
        g.drawString(player1Name + ": " + player1Score, 530, 30);

        g.setColor(Color.blue);  // color for player 2
        g.drawString(player2Name + ": " + player2Score, 30, 30);

        // Paddles
        g.setColor(Color.green);
        g.fillRect(player1X, 550, 100, 8);

        g.setColor(Color.blue);
        g.fillRect(player2X, 550, 100, 8);

        // Balls
        g.setColor(Color.green);
        g.fillOval(ball1PosX, ball1PosY, 20, 20);

        g.setColor(Color.blue);
        g.fillOval(ball2PosX, ball2PosY, 20, 20);

        // Win
             if (totalBricks <= 0) {
          play = false;
          ball1XDir = ball1YDir = ball2XDir = ball2YDir = 0;
            
          g.setColor(Color.red);
          g.setFont(new Font("serif", Font.BOLD, 30));
            
          if (player1Score > player2Score) {
              g.drawString(player1Name + " Won!", 240, 300);
          } else if (player2Score > player1Score) {
              g.drawString(player2Name + " Won!", 240, 300);
          } else {
              g.drawString("It's a Tie!", 260, 300);
          }
      
          g.setFont(new Font("serif", Font.BOLD, 20));
          g.drawString("Press Enter to Restart", 230, 350);
        }


        // Game Over
        if (ball1PosY > 570 && ball2PosY > 570) {
            play = false;
            ball1XDir = ball1YDir = ball2XDir = ball2YDir = 0;

            g.setColor(Color.red);
            g.setFont(new Font("serif", Font.BOLD, 30));

            if (player1Score > player2Score) {
                g.drawString(player1Name + " Won!", 240, 300);
            } else if (player2Score > player1Score) {
                g.drawString(player2Name + " Won!", 240, 300);
            } else {
                g.drawString("It's a Tie!", 260, 300);
            }

            g.setFont(new Font("serif", Font.BOLD, 20));
            g.drawString("Press Enter to Restart", 230, 350);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (play) {
            Rectangle ballRect1 = new Rectangle(ball1PosX, ball1PosY, 20, 20);
            Rectangle ballRect2 = new Rectangle(ball2PosX, ball2PosY, 20, 20);
            Rectangle paddleRect1 = new Rectangle(player1X, 550, 100, 8);
            Rectangle paddleRect2 = new Rectangle(player2X, 550, 100, 8);

            if (ballRect1.intersects(paddleRect1)) {
                ball1YDir = -ball1YDir;
            }
            if (ballRect2.intersects(paddleRect2)) {
                ball2YDir = -ball2YDir;
            }

            // Ball 1 - Brick collision
            for (int i = 0; i < map.map.length; i++) {
                for (int j = 0; j < map.map[0].length; j++) {
                    if (map.map[i][j] > 0) {
                        int brickX = j * map.brickWidth + 80;
                        int brickY = i * map.brickHeight + 50;
                        int brickWidth = map.brickWidth;
                        int brickHeight = map.brickHeight;

                        Rectangle brickRect = new Rectangle(brickX, brickY, brickWidth, brickHeight);

                        if (ballRect1.intersects(brickRect)) {
                            map.setBrickValue(0, i, j);
                            totalBricks--;
                            player1Score += 2;
                            ball1Speed = Math.min(ball1Speed * 1.10f, 4.0f);

                            if (ball1PosX + 19 <= brickX || ball1PosX + 1 >= brickX + brickWidth) {
                                ball1XDir = -ball1XDir;
                            } else {
                                ball1YDir = -ball1YDir;
                            }
                        }
                    }
                }
            }

            // Ball 2 - Brick collision
            for (int i = 0; i < map.map.length; i++) {
                for (int j = 0; j < map.map[0].length; j++) {
                    if (map.map[i][j] > 0) {
                        int brickX = j * map.brickWidth + 80; 
                        int brickY = i * map.brickHeight + 50;
                        int brickWidth = map.brickWidth;
                        int brickHeight = map.brickHeight;

                        Rectangle brickRect = new Rectangle(brickX, brickY, brickWidth, brickHeight);

                        if (ballRect2.intersects(brickRect)) {
                            map.setBrickValue(0, i, j);
                            totalBricks--;
                            player2Score += 2;
                            ball2Speed = Math.min(ball2Speed * 1.10f, 4.0f);

                            if (ball2PosX + 19 <= brickX || ball2PosX + 1 >= brickX + brickWidth) {
                                ball2XDir = -ball2XDir;
                            } else {
                                ball2YDir = -ball2YDir;
                            }
                        }
                    }
                }
            }

            ball1PosX += ball1XDir * ball1Speed;
            ball1PosY += ball1YDir * ball1Speed;
            ball2PosX += ball2XDir * ball2Speed;
            ball2PosY += ball2YDir * ball2Speed;

            if (ball1PosX < 0 || ball1PosX > 670) ball1XDir = -ball1XDir;
            if (ball1PosY < 0) ball1YDir = -ball1YDir;
            if (ball2PosX < 0 || ball2PosX > 670) ball2XDir = -ball2XDir;
            if (ball2PosY < 0) ball2YDir = -ball2YDir;

            if (moveRightP1 && player1X < 600) player1X += 6;
            if (moveLeftP1 && player1X > 10) player1X -= 6;
            if (moveRightP2 && player2X < 600) player2X += 6;
            if (moveLeftP2 && player2X > 10) player2X -= 6;

            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) moveRightP1 = true;
        if (e.getKeyCode() == KeyEvent.VK_LEFT) moveLeftP1 = true;
        if (e.getKeyCode() == KeyEvent.VK_D) moveRightP2 = true;
        if (e.getKeyCode() == KeyEvent.VK_A) moveLeftP2 = true;

        //Enter to restart the game
        if (e.getKeyCode() == KeyEvent.VK_ENTER && !play) {
            // reinitializing all variables
            play = true;

            ball1PosX = 120;
            ball1PosY = 350;
            ball1XDir = -1;
            ball1YDir = -2;

            ball2PosX = 250;
            ball2PosY = 350;
            ball2XDir = 1;
            ball2YDir = -2;

            ball1Speed = 1.0f;
            ball2Speed = 1.0f;

            player1X = 310;
            player2X = 310;

            player1Score = 0;
            player2Score = 0;

            totalBricks = 60;

            MapGenerator map = new MapGenerator(6, 10);

            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) moveRightP1 = false;
        if (e.getKeyCode() == KeyEvent.VK_LEFT) moveLeftP1 = false;
        if (e.getKeyCode() == KeyEvent.VK_D) moveRightP2 = false;
        if (e.getKeyCode() == KeyEvent.VK_A) moveLeftP2 = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}













