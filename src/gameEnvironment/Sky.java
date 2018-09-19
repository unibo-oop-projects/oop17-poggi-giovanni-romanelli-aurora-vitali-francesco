package gameEnvironment;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import game.SpeedManager;
import mainCharacter.MainCharacter;
import util.Resource;

/**
 * @author Poggi Giovanni
 *
 * This class create and manage all elements in the "Sky" of the game.
 */
public class Sky extends Ambientation {
	
	/**
	 * The following fields, in order of declaration, are used to save a list of all type of clouds of the game,
	 * to save the image of cloud, to save the main character.
	 */
	private List<ImageCloud> listOfCloud;
	private BufferedImage cloud;
	private MainCharacter mainCharacter;

	/**
	 * Prepare all object "Cloud" to use in the game and set their position in the sky.
	 * 
	 * @param width
	 * 				width of the game
	 */
	public Sky(int width) {
		cloud = Resource.getResouceImage("res/cloud.PNG");	//load image of cloud
		listOfCloud = new ArrayList<ImageCloud>();			
		
		ImageCloud imageCloud = new ImageCloud();			//create a cloud
		imageCloud.positionX = 0;							//set x pos
		imageCloud.positionY = 30;							//set y pos
		listOfCloud.add(imageCloud);						//put image in the array
		
		imageCloud = new ImageCloud();
		imageCloud.positionX = 150;
		imageCloud.positionY = 40;
		listOfCloud.add(imageCloud);
		
		imageCloud = new ImageCloud();
		imageCloud.positionX = 300;
		imageCloud.positionY = 500;
		listOfCloud.add(imageCloud);
		
		imageCloud = new ImageCloud();
		imageCloud.positionX = 450;
		imageCloud.positionY = 20;
		listOfCloud.add(imageCloud);
		
		imageCloud = new ImageCloud();
		imageCloud.positionX = 600;
		imageCloud.positionY = 60;
		listOfCloud.add(imageCloud);
	}
	
	/**
	 * @author Poggi Giovanni
	 *
	 * This class describe how is made the object "Cloud" in the game.
	 */
	private class ImageCloud {
		float positionX;
		int positionY;
	}

	@Override
	public void update() {
		Iterator<ImageCloud> itr = listOfCloud.iterator();			//take all cloud from array
		ImageCloud firstElement = itr.next();
		firstElement.positionX -= SpeedManager.getSpeed()/8;	
		while(itr.hasNext()) {										//update all position of cloud 
			ImageCloud element = itr.next();
			element.positionX -= SpeedManager.getSpeed()/8;
		}
		if(firstElement.positionX < -cloud.getWidth()) {			//if the cloud is out of screen...
			listOfCloud.remove(firstElement);						//...remove it
			//firstElement.positionX = GameWindow.SCREEN_WIDTH;
			listOfCloud.add(firstElement);							//add new cloud
		}		
	}

	@Override
	public void drawEnvironment(Graphics env) {
		for(ImageCloud imgLand : listOfCloud) {										//take all image of cloud...
			env.drawImage(cloud, (int) imgLand.positionX, imgLand.positionY, null);	//...and print it
		}
	}
}