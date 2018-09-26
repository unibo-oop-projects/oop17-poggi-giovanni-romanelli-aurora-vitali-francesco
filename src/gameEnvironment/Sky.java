package gameEnvironment;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import util.Resource;
import view.GameWindow;

/**
 * @author POGGI GIOVANNI
 *
 * This class create and manage all elements in the "Sky" of the game.
 */
public class Sky extends Ambientation {
	
	/**
	 * The following fields, in order of declaration, are used to save a list of all type of clouds of the game,
	 * to save the image of cloud.
	 */
	private List<ImageCloud> listOfCloud;
	private BufferedImage cloud;

	/**
	 * Prepare all object "Cloud" to use in the game and set their position in the sky.
	 * 
	 * @param width
	 * 				width of the game
	 */
	public Sky(int width) {
		cloud = Resource.getResouceImage("res/gameEnvironment/cloud.PNG");
		listOfCloud = new ArrayList<ImageCloud>();			
		
		ImageCloud imageCloud = new ImageCloud();
		imageCloud.positionX = 0;
		imageCloud.positionY = 30;
		listOfCloud.add(imageCloud);
		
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
	 * @author POGGI GIOVANNI
	 *
	 * This class describe how is made the object "Cloud" in the game.
	 */
	private class ImageCloud {
		float positionX;
		int positionY;
	}

	@Override
	public void update(double speed) {
		Iterator<ImageCloud> itr = listOfCloud.iterator();
		ImageCloud firstElement = itr.next();
		firstElement.positionX -= speed/8;	
		while(itr.hasNext()) {
			ImageCloud element = itr.next();
			element.positionX -= speed/8;
		}
		if(firstElement.positionX < -cloud.getWidth()) {			//if the cloud is out of screen...
			listOfCloud.remove(firstElement);						//...remove it
			firstElement.positionX = GameWindow.SCREEN_WIDTH;
			listOfCloud.add(firstElement);
		}		
	}

	@Override
	public void drawEnvironment(Graphics env) {
		for(ImageCloud imgLand : listOfCloud) {										//take all image of cloud...
			env.drawImage(cloud, (int) imgLand.positionX, imgLand.positionY, null);	//...and print it
		}
	}
}