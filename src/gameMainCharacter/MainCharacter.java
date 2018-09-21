package gameMainCharacter;

import java.awt.Graphics;
import java.awt.Rectangle;


/**
 * @author Francesco Vitali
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
     * 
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
     * 
     */
    public abstract void reset();

}