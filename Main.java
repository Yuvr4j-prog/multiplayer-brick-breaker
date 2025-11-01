import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Ask players for their names
        String player1Name = JOptionPane.showInputDialog("Enter Player 1's name:");
        if (player1Name == null || player1Name.length() == 0 ) player1Name = "Player 1";

        String player2Name = JOptionPane.showInputDialog("Enter Player 2's name:");
        if (player2Name == null || player2Name.length() == 0) player2Name = "Player 2";

        JFrame frame = new JFrame();
        GamePlay gameplay = new GamePlay(player1Name, player2Name);  // Pass names to GamePlay

        
        frame.setBounds(10, 10, 700, 600);
        frame.setTitle("Multiplayer Brick Breaker");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(gameplay);
        frame.setVisible(true);
    }
}



