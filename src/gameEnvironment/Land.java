package gameEnvironment;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import util.Resource;

/**
 * @author Poggi Giovanni
 * 
 * This class create and manage all type of land in the game.
 */
public class Land extends Ambientation {
	
	/**
	 * The following fields, in order of declaration, are used to save the vertical postion of the land,
	 * to save in a list all type of game's land, to save the first, second and third sprite of land and
	 * to save the main character. 
	 */
	private static final int POSY_OF_LAND = 103;//vertical position of land, it is the best value after tried tons of values
	private List<ImageLand> listOfAllLand;		//array with all of the kind of image of land
	private BufferedImage firstSpriteOfLand;	//first type of land
	private BufferedImage secondSpriteOfLand;	//second type of land
	private BufferedImage thirdSpriteOfLand;	//third type of land
	private MainCharacter mainCharacter;
	
	/**
	 * Prepare the fields to use and set the all type of images' land.
	 * 
	 * @param mainCharacter of the game
	 * @param width of the game
	 */
	public Land(MainCharacter mainCharacter, int width) {
		this.mainCharacter = mainCharacter;
		firstSpriteOfLand = Resource.getResouceImage("res/land1.png");	//load first type of land
		secondSpriteOfLand = Resource.getResouceImage("res/land2.png");	//load second type of land
		thirdSpriteOfLand = Resource.getResouceImage("res/land3.png");	//load third type of land
		int numberOfLand = width / firstSpriteOfLand.getWidth(); 		//calculate how many lands to insert-AAA-try [...]+ 2; is it better or not?!
		listOfAllLand = new ArrayList<ImageLand>();						//create an array to insert of all image of lands
		for(int i = 0; i < numberOfLand; i++) {							//for to insert random lands on array
			ImageLand imageLand = new ImageLand();						//create variable to set image of land
			imageLand.positionX = i * firstSpriteOfLand.getWidth();		//set an increase position of image of land
			setLand(imageLand);											//choose a land from 3 type of it
			listOfAllLand.add(imageLand);								//add image of lands into list of all land
		}
	}
	
	/**
	 * This method choose randomly what type of land to insert.
	 * 
	 * @return number of the type of land
	 */
	private int getTypeOfLand() {
		Random rand = new Random();			//create a random variable
		int landToChoose = rand.nextInt(3);	//choose randomly 0, 1 or 2, type of image of land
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
	 * @param imgLand to use in the game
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
	 * @author Poggi Giovanni
	 * 
	 * This class describe how is made the object of imageland in the game.
	 */
	private class ImageLand {
		float positionX;		//position of the image of land
		BufferedImage image;	//image of land to display
	}

	@Override
	public void update() {
		Iterator<ImageLand> itr = listOfAllLand.iterator();							//create an iterator of all lands
		ImageLand firstElement = itr.next();										//first land to print
		firstElement.Xposition -= mainCharacter.getSpeedX();						//move the pos of land
		float previousPosX = firstElement.positionX;								//save previous pos
		while(itr.hasNext()) {														//set all new position of land
			ImageLand anotherLand = itr.next();
			anotherLand.positionX = previousPosX + firstSpriteOfLand.getWidth();	//move position of a land
			previousPosX = anotherLand.positionX;									//save old pos
		}
		if(firstElement.positionX < -firstSpriteOfLand.getWidth()) {				//when land is out of screen...
			listOfAllLand.remove(firstElement);										//...delete it
			firstElement.positionX = previousPosX + firstSpriteOfLand.getWidth();	//update pos
			setLand(firstElement);													//add another land
			listOfAllLand.add(firstElement);										//add land to list of all land
		}
	}
	
	@Override
	public void drawEnvironment(Graphics env) {
		for(ImageLand imgLand : listOfAllLand) {										//take all image of land...
			env.drawImage(imgLand.image, (int) imgLand.positionX, POSY_OF_LAND, null);	//...and print it
		}
	}
	
	//+++TRY TO ADD ISOUTOFSCREEN IN THIS PLACE+++ is the last if in update method
}