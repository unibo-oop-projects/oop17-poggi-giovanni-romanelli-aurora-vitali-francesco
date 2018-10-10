package view.window;

import controller.game.Control;
import javax.swing.JFrame;
import util.Difficulty;

/**
 * This class create, manage and run the window of the game.
 * 
 * @author POGGI GIOVANNI, FRANCESCO VITALI, AURORA ROMANELLI
 */
public class GameWindow extends JFrame implements View {

  /**
   * Serial version UID of the class GameWindow.
   */
  private static final long serialVersionUID = 1L;
  
  /**
   * The following fields, in order of declaration, are used to
   * save the width of the screen and the
   * field gameScreen of control class.
   */
  public static final int SCREEN_WIDTH = 575;
  private Control gameScreen;

  /**
   * Create and manage the window of the game.
   */
  public GameWindow() {
    super("Dino Runner Game");
    setSize(SCREEN_WIDTH, 185);
    setLocation(400, 200);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setResizable(false);
  }

  @Override
  public void startGame() {
    gameScreen = new Control();
    addKeyListener(gameScreen);
    add(gameScreen);
    setVisible(true);
    gameScreen.gameStart();
  }

  @Override
  public void startFixedGame(Difficulty diff) {
    gameScreen = new Control(diff);
    addKeyListener(gameScreen);
    add(gameScreen);
    setVisible(true);
    gameScreen.gameStart();
  }
}
