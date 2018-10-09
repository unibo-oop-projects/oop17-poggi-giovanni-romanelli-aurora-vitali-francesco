package game.mainCharacter;

import java.awt.Graphics;
import java.awt.Rectangle;

/**
 * @author FRANCESCO VITALI
 * 
 */
public abstract class MainCharacter {

    /**
     * @param g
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
     * This method controls the main character's jumping state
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
     * This method resets the main character in his starting position
     */
    public abstract void reset();

}