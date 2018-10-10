package view.windows;

import controller.game.Control;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * This class creates and runs the window of the game when the game is over.
 * Furthermore it interacts with the Model classes through Control class for example
 * for saving final scores.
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
  private JLabel label;
  private JTextField text;
  private JButton savePlayerNameButton;
  private JButton playAgainButton;
  private JButton exit;


  /**
   * Create and manage the window when the game is over.
   * @param control object from the class Control
   */
  public GameOverWindow(Control control) {

    super("Game Over");
    
    this.text = new JTextField(10);
    this.label = new JLabel("YOU LOSE!! Here write your name: ");
    this.savePlayerNameButton = new JButton("Enter");
    this.playAgainButton = new JButton("Play again");
    this.exit = new JButton("Exit");
    
    setSize(SCREEN_WIDTH, 100);
    setLocation(450, 250);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);
    setVisible(true);
    setLayout(new FlowLayout(FlowLayout.CENTER));
    
    savePlayerNameButton.addActionListener(e -> {
      control.addToRanking(text.getText());
      savePlayerNameButton.setEnabled(false);
    });

    playAgainButton.addActionListener(e -> {
      this.dispose();
      control.gameReset();
      control.gameStart(); 
    });

    exit.addActionListener(e -> {
      System.exit(0);
    });

    add(label);
    add(text);
    add(savePlayerNameButton);
    add(playAgainButton);
    add(exit);
  }
}
