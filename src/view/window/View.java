package view.window;

import util.Difficulty;

/**
 * Interface of Game Window.
 * 
 * @author GIOVANNI POGGI, FRANCESCO VITALI, AURORA ROMANELLI
 */
public interface View {

  /**
   * This method start the game.
   */
  void startGame();

  /**
   * This method star the game in fixed mode.
   * @param diff the difficult of the game.
   */
  void startFixedGame(Difficulty diff);
}