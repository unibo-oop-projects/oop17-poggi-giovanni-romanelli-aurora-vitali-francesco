package game.speed;

/**
 * @author ROMANELLI AURORA
 *
 */
public class ProgressiveSpeed extends SpeedManager {

	private static final double MAX_SPEED =  8;
    private static final double INC =  0.003;
    
	private double acceleration;
	private float x;
	
    public ProgressiveSpeed() {
    	super();
        this.speed = START_SPEED;
        this.acceleration = 0;
        this.x = 0;
        this.mode = false;
        
    }
    
    private double incAcceleration() {
        increaseX();
        acceleration = ((Math.log(x + 1)) / (Math.log(2)));
        return  acceleration;
    }

    private double increaseX () {
        x +=INC; 
        return x;
    }
    
	public void updateSpeed() {
	    if (mode == false) {
	        if (speed < MAX_SPEED) {
	            speed = START_SPEED + incAcceleration();
	        }
	        else  if (speed >= MAX_SPEED) {
	            speed = MAX_SPEED;
	        }
	    }

	}

	@Override
	public void reset() {
		 super.reset();
	     this.speed = START_SPEED;
	     this.acceleration = 0;
	     this.x = 0;
	}
	

}
