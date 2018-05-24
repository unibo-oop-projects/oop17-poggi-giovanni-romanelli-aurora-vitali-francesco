package Game.obstacles;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.Random;

import util.Resource;

public class Land extends Ambientation {
	
	private BufferedImage firstSpriteOfLand;
	private BufferedImage secondSpriteOfLand;
	private BufferedImage thirdSpriteOfLand;

	public Land(int width) {
		firstSpriteOfLand = Resource.getResouceImage("res/land1.png");
		secondSpriteOfLand = Resource.getResouceImage("res/land2.png");
		thirdSpriteOfLand = Resource.getResouceImage("res/land3.png");
		int numberOfLand = width / firstSpriteOfLand.getWidth(); // + 2; WHY?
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
