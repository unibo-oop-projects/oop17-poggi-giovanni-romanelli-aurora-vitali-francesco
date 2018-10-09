package game.speed;
import java.lang.Math;
import util.Difficulty;

/**
 * @author ROMANELLI AURORA
 *
 */
public abstract class SpeedManager implements Speed {

  /**
 * 
 */
public static final double START_SPEED =  2;
    
    protected double speed;
    protected Boolean mode;

    public SpeedManager() {

	}


    /**
     * @return
     */
    public double getSpeed() {
        return speed;
    }


    
    @Override
    public void reset() {
    	
    };

    @Override
    public void start() {
        reset();//?
    }
    /**
     * 
     */
    public abstract void updateSpeed();
}
