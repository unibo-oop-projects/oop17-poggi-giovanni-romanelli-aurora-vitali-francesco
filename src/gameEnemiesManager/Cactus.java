package gameEnemiesManager;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

/**
 * @author Giovanni
 *
*/
public class Cactus extends Enemy {

	/**
	 * CIao poggi
	 * 
	 * 
	 * 
	 */
	private static final int POSY_IN_THE_LAND = 125;//vertical position of cactus, it change if the pos of land change
	private int positionX;							//x position
	private int width;								//width of rectangle of cactus
	private int height;								//height of rectangle of cactus
	private BufferedImage image;					//place to uplad one of the two images of cactus	
	private Rectangle rectangle;					//rectangle where put cactus
	private MainCharacter mainCharacter;
	
	/* Set Cactus of the Land */
	public Cactus(int positionX, int width, int height, BufferedImage image) {
		this.positionX = positionX;		//set x position of cactus
		this.width = width;				//set width of cactus
		this.height = height;			//set height of cactus
		this.image = image;				//set one of the two images of the cactus
		this.mainCharacter = mainCharacter;
		rectangle = new Rectangle();	//create a rectangle for the cactus
	}
	
	/* Create the Rectangle of the Image of Cactus */
	@Override
	public Rectangle getBound() {
		rectangle = new Rectangle();
		rectangle.x = (int) positionX + (image.getWidth() - width)/2;						//set x pos
		rectangle.y = POSY_IN_THE_LAND - image.getHeight() + (image.getHeight() - height)/2;//set y pos
		rectangle.width = width;															//set width
		rectangle.height = height;															//set height
		return rectangle;
	}
	
	/* Control if the Cactus if Out of the Screen */
	
	@Override
	public boolean isOutOfScreen() {
		if(positionX < -image.getWidth()) {
			return true;
		}
		return false;
	}

	/* Update Environment */
	@Override
	public void update() {
		positionX -= mainCharacter.getSpeedX();
	}

	/* Draw Environment */
	@Override
	public void drawEnvironment(Graphics env) {
		env.drawImage(image, positionX, POSY_IN_THE_LAND - image.getHeight(), null);	//print image of cactus
		//env.setColor(Color.red); +++useless???+++
	}
}