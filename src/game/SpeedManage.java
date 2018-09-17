package game;

public class SpeedManage implements Speed {
	/*
	 * idea di fare due costruttori il primo senza parametri da richiamare per la modalità
	 *  normale e uno con il parametro della difficoltà per inserire semplice/interm/diff
	 */

    public static final float START_SPEED =  3.0f;
    private static final float MAX_SPEED =  8;

  private Integer score;
  private float speedX;
  private float speedY; //final se inteso solo come ampiezza del salto
  private double currentSpeed;
  private double acceleration;

	@Override
	public Integer getScore() {
		return score;
	}

	@Override
	public float getSpeedX() {//private
		return speedX;
	}

	@Override
	public float getSpeedY() {//private
		return speedY;
	}
	
	@Override
    public void setSpeedX(float difficulty) {
		
	}

    public double getCurrentSpeed() {
			return currentSpeed;
    }

    public void setCurrentSpeed(double currentSpeed) {
      this.currentSpeed = currentSpeed;
    }

	public double getAcceleration() {
			return acceleration;
		}
	    
	private void calculateSpeed() {
      if (currentSpeed < MAX_SPEED) {
	    currentSpeed += acceleration;
	  }
	   else  if (currentSpeed >= MAX_SPEED) {
	     currentSpeed = MAX_SPEED;
	   }
	  } 
	     
	private void acceleration() {
		if ()
		//log 2 (x)
	}

	  @Override
	    public void reset() {
	      score=0;
	      speedX = START_SPEED;

	    }

	  @Override
	    public void start() {
	      reset();//?
	    }
}
