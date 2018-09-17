package game;

import java.lang.Math;
// Fare una enum a inizio classe con lo switch?
/**
 * @author Romanelli Aurora
 *
 */
public class SpeedManage implements Speed {
	/*
	 * idea di fare due costruttori il primo senza parametri da richiamare per la modalità
	 *  normale e uno con il parametro della difficoltà per inserire semplice/interm/diff
	 */

  public static final float START_SPEED =  4.0f;
  private static final float MAX_SPEED =  8;

  private Integer score;
  private float speedX;
  private float speedY; //final se inteso solo come ampiezza del salto
  private double currentSpeed;
  private double acceleration;
  private float x;
  

  /**
   * Constructor to initialize the variable
   * @param score Player's score
   * @param speedX speed of the x coordinate
   * @param currentSpeed current speed
   * @param acceleration accelerations
   * @param x speed increase parameter
   * 
   */

  public SpeedManage() {
    this.score = 0;
    this.speedX = START_SPEED;
    this.currentSpeed = START_SPEED;
    this.acceleration = 0;
    this.x = 0;
  }

public SpeedManage(String difficulty) {
    this.score = 0;
    switch (difficulty) {
	case "EASY": this.currentSpeed = 4;
		break;

	case "INTER": this.currentSpeed = 7;
		break;
		
	case "HARD": this.currentSpeed = 9;
	break;	
	}
  }
    
    public Integer getScore() {
      return score;
  }

  @Override
    public float getSpeedX() {
      return speedX;
  }

	@Override
	public float getSpeedY() {
		return speedY;
	}
	
  @Override
    public void setSpeedX(float difficulty) {
  }

  public double getCurrentSpeed() {
    calculateSpeed(); //?
    return currentSpeed;
  }

  /*private setCurrentSpeed(double currentSpeed) {//?
      this.currentSpeed = currentSpeed;
    }*/

	    
	private void calculateSpeed() {
      if (currentSpeed < MAX_SPEED) {
	    currentSpeed += incAcceleration();
	  }
	   else  if (currentSpeed >= MAX_SPEED) {
	     currentSpeed = MAX_SPEED;
	   }
	  } 
	     
	private double incAcceleration() {
		//acceleration = Math.log(x+1)/Math.log(2);
		return  Math.log(x+1)/Math.log(2);
	}

  @Override
    public void reset() {
    this.score = 0;
    this.speedX = START_SPEED;
    this.currentSpeed = START_SPEED;
    this.acceleration = 0;
    this.x = 0;
  }

	  @Override
	    public void start() {
	      reset();//?
	    }
}
