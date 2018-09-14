package gameEnvironment;

import java.awt.Graphics;

/**
 * @author Poggi Giovanni
 * 
 * This class is abstract because, if we want to add some different object in the "sky", we can use this class 
 * to implement some general methods.
 */
public abstract class Ambientation {
	/**
	 * This class refresh the game and update all elements in the "Sky"
	 */
	public abstract void update();
	/**
	 * This method draw the environment of the game
	 * 
	 * @param env is the environment of all element of the game
	 */
	public abstract void drawEnvironment(Graphics env);
}
