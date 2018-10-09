package game.speed;

/**
 * @author Romanelli Aurora 
 */
public interface Speed {


  /**
   * Set score to zero and reset speed.
   */
  public void reset();

  /**
  * Initiate increasing speed and score.
  */
  public void start();

  /** 
   * @return Speed X
   */
  public double getSpeed();

  /**
   * @return Speed Y
   */
  
  //public  float getSpeedY();
  /**
   * @return Player's score
   */
  
  //public Integer getScore();

  /**
   * Speed to a specific value of 3 available.
   * 
   * @param difficulty to set speed
   */
  ///public  void setSpeedX(int difficulty);//Opzionale

}
