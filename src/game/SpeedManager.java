package game;

import java.lang.Math;
// Fare una enum a inizio classe con lo switch?
/**
 * @author Romanelli Aurora
 *
 */
public class SpeedManager implements Speed {
    /*
     * idea di fare due costruttori il primo senza parametri da richiamare per la modalit�
     *  normale e uno con il parametro della difficolt� per inserire semplice/interm/diff
     */

    public static final double START_SPEED =  4;
    private static final double MAX_SPEED =  8;
    private static final double INC =  0.003;


    private Integer score = 0;
    // private float speedX;
    //private float speedY; //final se inteso solo come ampiezza del salto
    private double speed;
    private double acceleration;
    private float x;
    int steps = 0;
    //private bool mode;//?


    /**
     * Constructor to initialize the variable
     * @param score Player's score
     * @param speedX speed of the x coordinate
     * @param currentSpeed current speed
     * @param acceleration accelerations
     * @param x speed increase parameter
     * 
     */

    public SpeedManager() {
        this.score = 0;
        //this.speedX = START_SPEED;
        this.speed = START_SPEED;
        this.acceleration = 0;
        this.x = 0;
    }

    /**
     * @param difficulty
     */
    public SpeedManager(String difficulty) {
        this.score = 0;
        switch (difficulty) {
        case "EASY": this.speed = 4;
        break;

        case "INTER": this.speed = 7;
        break;

        case "HARD": this.speed = 9;
        break;	
        }
    }

    /**
     * @return
     */
    public Integer getScore() {
    	if(steps >=32/(int)speed) {
    		System.out.println("speed"+(int)speed);
    		System.out.println("tetto"+32/(int)speed);
        	score++;
        	steps=0;
        }
        else {
        	steps++;
        	System.out.println(steps);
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
    	
        //calculateSpeed(); //?
        return speed;
    }

    /**
     * 
     */
    public void calculateSpeed() {
        if (speed < MAX_SPEED) {
            speed = START_SPEED + incAcceleration();
        }
        else  if (speed >= MAX_SPEED) {
            speed = MAX_SPEED;
        }
        
        //System.out.println(speed);
    } 

    private double incAcceleration() {
        increaseX();
        acceleration = ((Math.log(x + 1)) / (Math.log(2)));
        System.out.println("acc "+acceleration);
        return  acceleration;
    }

    private double increaseX () {
        x +=INC; 
        return x;

    }
    @Override
    public void reset() {
        this.score = 0;
        this.speed = START_SPEED;
        this.acceleration = 0;
        this.x = 0;
    }

    @Override
    public void start() {
        reset();//?
    }
}
