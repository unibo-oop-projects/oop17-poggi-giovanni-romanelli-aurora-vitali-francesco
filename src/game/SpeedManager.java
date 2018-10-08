package game;
import java.lang.Math;
import util.Difficulty;
// Fare una enum a inizio classe con lo switch?
/**
 * @author Romanelli Aurora
 *
 */
public abstract class SpeedManager implements Speed {
    /*
     * idea di fare due costruttori il primo senza parametri da richiamare per la modalit�
     *  normale e uno con il parametro della difficolt� per inserire semplice/interm/diff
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

    public abstract void updateSpeed();
    
    @Override
    public void reset() {
    	
    };

    @Override
    public void start() {
        reset();//?
    }
}
