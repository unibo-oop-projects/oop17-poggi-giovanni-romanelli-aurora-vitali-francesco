package controller.game;

/**
 * Link the model part of code to view one.
 * 
 * @author ROMANELLI AURORA
 *
 */
public interface Controller {
  /**
   * Methods that include all restart (enemies, main character, score ...).
   */
  public void startGame();

  /**
   * Methods that include all reset (enemies, main character, score ...).
   */
  public void gameOver();

  /**
   * Methods that include all update (enemies, main character, score ...).
   */
  public void gameUpdate();

}
