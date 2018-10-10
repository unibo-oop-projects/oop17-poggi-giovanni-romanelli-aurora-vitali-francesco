package game.speed;

import util.Difficulty;

/**
 * This Class manages the game mode with the speed set by choosing between 3 different difficulties.
 * @author ROMANELLI AURORA
 *
 */
public class FixedSpeed implements SpeedManager {

    
  private double speed;
  private Boolean mode = false;
  private Difficulty diff;

  /**
   * Constructor.
   * @param difficulty difficulty of game.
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
      default:
        break;
    }
  }

  @Override
  public void updateSpeed() {
    this.speed = this.speed;
  }

  @Override
  public void reset() {
      mode = false;
       // TODO
  }

  @Override
  public void start() {
      mode = true;//????
        // TODO
  }

  @Override
  public double getSpeed() {
    return speed;
  }

}
