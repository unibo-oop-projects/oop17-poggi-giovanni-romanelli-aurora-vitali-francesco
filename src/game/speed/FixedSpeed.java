package game.speed;

import util.Difficulty;

public class FixedSpeed extends SpeedManager {


	private Difficulty diff;
	
    /**
     * @param difficulty
     */
    public FixedSpeed(Difficulty difficulty) {
    	super();
        this.mode = true;
        this.diff = difficulty;
        switch (diff) {
        case EASY: this.speed = 4;
        
        break;

        case MEDIUM: this.speed = 7;
        break;

        case HARD: this.speed = 10;
        break;	
        }
    }

	@Override
	public void updateSpeed() {
		this.speed = this.speed;
	}

}
