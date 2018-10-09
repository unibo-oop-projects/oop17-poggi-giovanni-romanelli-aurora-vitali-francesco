package util;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * @author FRANCESCO VITALI, POGGI GIOVANNI
 *
 * This class manage the animation of the main character and choose when use each frame.
 */
public class Animation {
	
	/**
	 * The following fields, in order of declaration, are used to save in a list all frame of the main character,
	 * to save the time to wait before change the frame of the main character, to save the current frame that the
	 * game use, to save the previous time of the running game.
	 */
	private List<BufferedImage> list;
	private long deltaTime;
	private int currentFrame = 0;
	private long previousTime;
	
	/**
	 * Prepare the field to use to create the animation of the main character.
	 * 
	 * @param deltaTime
	 * 				delta time is the time to wait to change frame of the main character
	 */
	public Animation(int deltaTime) {
		this.deltaTime = deltaTime;
		list = new ArrayList<BufferedImage>();
		previousTime = 0;
	}

	/**
	 * This method change the frame of the main character if the delta time is passed. 
	 */
	public void updateFrame() {
		if (System.currentTimeMillis() - previousTime >= deltaTime) {
			currentFrame++;
			if (currentFrame >= list.size()) {
				currentFrame = 0;
			}
			previousTime = System.currentTimeMillis();
		}
	}

	/**
	 * This method add a frame in the list of all frame.
	 * 
	 * @param image
	 * 				the frame to add
	 */
	public void addFrame(BufferedImage image) {
		list.add(image);
	}

	/**
	 * This method return the current frame that the game is using.
	 * 
	 * @return a frame
	 */
	public BufferedImage getFrame() {
		return list.get(currentFrame);
	}
}