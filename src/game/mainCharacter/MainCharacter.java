package game.mainCharacter;

import java.awt.Graphics;
import java.awt.Rectangle;

/**
 * The MainCharacter class is the base abstract class that describes
 * the more important functionality of the main character.
 * 
 * @author FRANCESCO VITALI
 */
public abstract class MainCharacter {

  /**
   * This class controls the state of the main character and draws the frame
   * in a particular position with a particular appearance.
   * @param g object from Graphics class that encapsulates state information needed for the basic
   * rendering operations and here used for drawing the main character.
   */
  public abstract void draw(Graphics g);

  /**
   * 
   */
  public abstract void update();

  /** 
   * @return  
   */
  public abstract Rectangle getBound();
    
  /**
    * This method controls the main character's jumping state.
    */
  public abstract void jump();

  /**
   * @param isDown
   */
  public abstract void down(boolean isDown);

  /**
   * @param isDeath
   */
  public abstract void dead(boolean isDeath);

  /**
   * This method resets the main character in his starting position.
   */
  public abstract void reset();

}