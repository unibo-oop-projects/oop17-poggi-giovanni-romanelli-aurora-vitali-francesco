package util;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * This class manage the animation of the main character
 * and choose when use each frame.
 * 
 * @author FRANCESCO VITALI, POGGI GIOVANNI
 */
public class Animation {

  /**
   * This field save in a list all frame of the main character.
   */
  private List<BufferedImage> list;
  /**
   * This field save the time to wait before change the frame
   * of the main character.
   */
  private long deltaTime;
  /**
   * This field save the current frame that the game use.
   */
  private int currentFrame = 0;
  /**
   * This field save the previous time of the running game.
   */
  private long previousTime;

  /**
   * Prepare the field to use to create the animation
   * of the main character.
   * @param deltaTime is the time to wait to change frame of the main character.
   */
  public Animation(final int deltaTime) {
    this.deltaTime = deltaTime;
    list = new ArrayList<BufferedImage>();
    previousTime = 0;
  }

  /**
   * This method change the frame of the main character
   * if the delta time is passed.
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
   * @param image the frame to add
   */
  public void addFrame(final BufferedImage image) {
    list.add(image);
  }

  /**
   * This method return the current frame that the game is using.
   * @return a frame
   */
  public BufferedImage getFrame() {
    return list.get(currentFrame);
  }
}