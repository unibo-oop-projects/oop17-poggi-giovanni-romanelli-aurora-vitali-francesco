package game.speed;

/**
 * Interface for the two types of speed.
 * @author ROMANELLI AURORA 
 */
public interface SpeedManager {


  /**
   * .
   */
  public void reset();

  /**
  * Initiate
  */
  public void start();

  /** 
   * getter.
   * @return Speed 
   */
  public double getSpeed();

  /**
   * 
   */
  
  public void updateSpeed();


}
