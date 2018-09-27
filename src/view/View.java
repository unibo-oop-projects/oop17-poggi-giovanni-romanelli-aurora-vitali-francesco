package view;

import util.Difficulty;

/**
 * @author POGGI GIOVANNI, FRANCESCO VITALI
 *
 */
public interface View {
	
	/**
	 * This method start the game.
	 */
	public void startGame();

	void startFixedGame(Difficulty diff);

}