package Game.obstacles;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import util.Resource;

public class Land extends Ambientation {
	
	private List<ImageLand> listOfAllLand;
	private BufferedImage firstSpriteOfLand;
	private BufferedImage secondSpriteOfLand;
	private BufferedImage thirdSpriteOfLand;

	public Land(int width) {
		firstSpriteOfLand = Resource.getResouceImage("res/land1.png");
		secondSpriteOfLand = Resource.getResouceImage("res/land2.png");
		thirdSpriteOfLand = Resource.getResouceImage("res/land3.png");
		int numberOfLand = width / firstSpriteOfLand.getWidth(); // + 2; WHY?
		listOfAllLand = new ArrayList<ImageLand>();
		for(int i = 0; i < numberOfLand; i++) {
			ImageLand imageLand = new ImageLand();
			imageLand.Xposition = i * firstSpriteOfLand.getWidth();
			setLand(imageLand);
			listOfAllLand.add(imageLand);
		}
	}
	
	private int getTypeOfLand() {
		Random rand = new Random();
		int landToChoose = rand.nextInt(3);
		switch (landToChoose) {
		case 0: 
			return 1;
		case 1: 
			return 3;
		default:
			return 1;
		}
	}
	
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
	
	private class ImageLand {
		float Xposition;
		BufferedImage image;
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean isOutOfScreen() {
		// TODO Auto-generated method stub
		return false;
	}

}
