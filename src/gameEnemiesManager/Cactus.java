package gameEnemiesManager;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import game.SpeedManager;
import mainCharacter.MainCharacter;

/**
 * @author Poggi Giovanni 
 *
 * This class manage the obstacles named "Cactus" and refresh the element in the game every time something call
 * the method update. It also do the creation and the delete of the cactus in the game.   
 */
public class Cactus extends Enemy {

	/**
	 * The following fields, in order of declaration, are used to save the vertical position
	 * of the cactus in the game, to save the x position of the obstacle, to save the width and the
	 * height of the cactus, to save one of the two different image of cactus, to create the rectangle
	 * to put the cactus, to save the main character position. 
	 */
	private static final int POSY_IN_THE_LAND = 125;
	private int positionX;
	private int width;
	private int height;
	private BufferedImage image;	
	private Rectangle rectangle;
	private MainCharacter mainCharacter;
	
	/**
	 * Prepare the fields to use.
	 * 
	 * @param positionX 
	 * 				set the x position of cactus
	 * @param width
	 * 				set the width of cactus
	 * @param height
	 * 				set the height of cactus
	 * @param image
	 * 				set one of the two images of the cactus
	 * @param mainCharacter
	 * 				save the main character
	 */
	public Cactus(MainCharacter mainCharacter, int positionX, int width, int height, BufferedImage image) {
		this.positionX = positionX;
		this.width = width;
		this.height = height;
		this.image = image;
		this.mainCharacter = mainCharacter;
		rectangle = new Rectangle();
	}
	
	@Override
	public Rectangle getBound() {
		rectangle = new Rectangle();
		rectangle.x = (int) positionX + (image.getWidth() - width)/2;
		rectangle.y = POSY_IN_THE_LAND - image.getHeight() + (image.getHeight() - height)/2;
		rectangle.width = width;
		rectangle.height = height;
		return rectangle;
	}
	
	@Override
	public boolean isOutOfScreen() {
		if(positionX < -image.getWidth()) {
			return true;
		}
		return false;
	}
	
	@Override
	public void update() {
		positionX -= SpeedManager.getSpeed();
	}
	
	@Override
	public void drawEnvironment(Graphics env) {
		env.drawImage(image, positionX, POSY_IN_THE_LAND - image.getHeight(), null);
	}
}