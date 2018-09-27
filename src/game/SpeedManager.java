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

    public static final double START_SPEED =  4;
    

    protected Integer score;
    protected double speed;
   
    protected int steps;
    protected Boolean mode;//?

    

   


    public SpeedManager() {
		
		this.score = 0;
		this.steps = 0;
	}

	/**
     * @return
     */
    public Integer getScore() {//fare private e void
    	if(steps >=32/(int)speed) {
    		score++;
        	steps=0;
        }
        else {
        	steps++;
        	}
    	
        return score;
    }
    
    /**
     * @return
     */
    public Integer getFinalScore() {
    	return score;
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
    	this.score =0;
    };

    @Override
    public void start() {
        reset();//?
    }
}
