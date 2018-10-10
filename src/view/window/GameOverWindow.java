package view.window;

import controller.game.Control;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * 
 * @author FRANCESCO VITALI
 */
public class GameOverWindow extends JFrame {
  /**
   * The camp serialVersionUID is necessary for the correct operation of the view.
   */
  private static final long serialVersionUID = 1L;

  /**
   * The following fields, in order of declaration, are used to save the width of the screen and the
   * field control of control class.
   */
  public static final int SCREEN_WIDTH = 475;
  private JTextField text = new JTextField(10);
  private JLabel label = new JLabel("You lose, here write your name: ");
  private JButton savePlayerNameButton = new JButton("Enter");
  private JButton playAgainButton = new JButton("Play again");
  private JButton backToMenuButton = new JButton("Exit");


  /**
   * Create and manage the window when the game is over.
   * @param control 
   */
  public GameOverWindow(Control control) {

    super("Game Over");
    
    savePlayerNameButton.addActionListener(e -> {
      control.addToRanking(text.getText());
      savePlayerNameButton.setEnabled(false);
    });

    playAgainButton.addActionListener(e -> {
      this.dispose();
      control.gameReset();
      control.gameStart(); 
    });

    backToMenuButton.addActionListener(e -> {
      System.exit(0);
    });

    setSize(SCREEN_WIDTH, 100);
    setLocation(450, 250);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);
    setVisible(true);
    setLayout(new FlowLayout(FlowLayout.CENTER));
    add(label);
    add(text);
    add(savePlayerNameButton);
    add(playAgainButton);
    add(backToMenuButton);
  }
}
