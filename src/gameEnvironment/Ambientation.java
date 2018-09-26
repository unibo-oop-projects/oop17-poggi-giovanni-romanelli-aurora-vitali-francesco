package gameEnvironment;

import java.awt.Graphics;

/**
 * @author POGGI GIOVANNI
 *
 * This class is abstract because, if we want to add some different objects in the sky of the game, we can use 
 * this class to implements some general methods.
 */
public abstract class Ambientation {
	/**
	 * This class refresh and update all elements of the game in the "Sky".
	 * 
	 * @param speed 
	 * 				of the game.
	 */
	public abstract void update(double speed);
	/**
	 * This method draw the environment of the game.
	 * 
	 * @param env 
	 * 			is the environment of all element of the game.
	 */
	public abstract void drawEnvironment(Graphics env);
}