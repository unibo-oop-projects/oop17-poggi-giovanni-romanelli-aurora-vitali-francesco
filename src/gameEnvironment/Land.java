package gameEnvironment;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import util.Resource;

/**
 * @author POGGI GIOVANNI
 *
 * This class create and manage all type of lands in the game.
 */
public class Land extends Ambientation {
	
	/**
	 * The following fields, in order of declaration, are used to save the vertical position of the land,
	 * to save in a list all type of game's land, to save the first, second and third sprite of land. 
	 */
	private static final int POSY_OF_LAND = 103;
	private List<ImageLand> listOfAllLand;
	private BufferedImage firstSpriteOfLand;
	private BufferedImage secondSpriteOfLand;
	private BufferedImage thirdSpriteOfLand;
	
	/**
	 * Prepare the fields to use and set the all type of images' land.
	 * 
	 * @param width 
	 * 				the width of the game.
	 */
	public Land(int width) {
		firstSpriteOfLand = Resource.getResouceImage("res/gameEnvironment/land1.png");
		secondSpriteOfLand = Resource.getResouceImage("res/gameEnvironment/land2.png");
		thirdSpriteOfLand = Resource.getResouceImage("res/gameEnvironment/land3.png");
		int numberOfLand = width / firstSpriteOfLand.getWidth() + 2; 	//calculate how many lands to insert
		listOfAllLand = new ArrayList<ImageLand>();
		for(int i = 0; i < numberOfLand; i++) {							//insert random lands on array
			ImageLand imageLand = new ImageLand();
			imageLand.positionX = i * firstSpriteOfLand.getWidth();		//set an increase position of image of land
			setLand(imageLand);
			listOfAllLand.add(imageLand);
		}
	}
	
	/**
	 * This method choose randomly what type of land will be insert in the game.
	 * 
	 * @return number of the type of land to use.
	 */
	private int getTypeOfLand() {
		Random rand = new Random();			
		int landToChoose = rand.nextInt(3);
		switch (landToChoose) {
		case 0: 
			return 1;
		case 1: 
			return 2;
		default:
			return 3;
		}
	}

	/**
	 * This method set one of the all type of lands in the environment.
	 * 
	 * @param imgLand 
	 * 				what image of the land will be use in the game
	 */
	private void setLand(ImageLand imgLand) {
		int type = getTypeOfLand();
		switch (type) {
		case 1:
			imgLand.image = firstSpriteOfLand;
			break;
		case 2: 
			imgLand.image = secondSpriteOfLand;
			break;
		default:
			imgLand.image = thirdSpriteOfLand;
			break;
		}
	}

	/**
	 * @author POGGI GIOVANNI
	 * 
	 * This class describe how is made the object of imageland in the game.
	 */
	private class ImageLand {
		float positionX;
		BufferedImage image;
	}

	@Override
	public void update(double speed) {
		Iterator<ImageLand> itr = listOfAllLand.iterator();
		ImageLand firstElement = itr.next();
		firstElement.positionX -= speed;											//move the position of land
		float previousPosX = firstElement.positionX;								//save previous position
		while(itr.hasNext()) {														//set all new position of land
			ImageLand anotherLand = itr.next();
			anotherLand.positionX = previousPosX + firstSpriteOfLand.getWidth();
			previousPosX = anotherLand.positionX;									//save old position
		}
		if(firstElement.positionX < -firstSpriteOfLand.getWidth()) {				//when land is out of screen...
			listOfAllLand.remove(firstElement);										//...delete it
			firstElement.positionX = previousPosX + firstSpriteOfLand.getWidth();	//update position
			setLand(firstElement);
			listOfAllLand.add(firstElement);
		}
	}
	
	@Override
	public void drawEnvironment(Graphics env) {
		for(ImageLand imgLand : listOfAllLand) {										
			env.drawImage(imgLand.image, (int) imgLand.positionX, POSY_OF_LAND, null);	
		}
	}
}