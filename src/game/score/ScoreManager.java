package game.score;

import game.speed.SpeedManager;

/**
 * This class manage part of calculation of score.
 * @author ROMANELLI AURORA
 *
 */
public class ScoreManager implements Score {

  private Integer score;
  private int steps;
  private final SpeedManager speed;
  RankingManager hm = new RankingManager();
   
  /**
   * Constructor.
   * @param speed for calculation because are connected to the speed
   */
  public ScoreManager(final SpeedManager speed) {
    this.score = 0;
    this.steps = 0;
    this.speed = speed;
    	//this.addScore();
    	//this.stampa();	
  }

	/**
     * @return
     */
  public Integer getFinalScore() {
    return score;
  }

  public void stampa() {
    System.out.print(hm.getHighscoreString());
		//System.out.print(hm.getScores().toString()+"\n");
  }
	
  public void addScore(final String name) { //*** TOGLIERE***//
		
        /*hm.addScore("Bart",240);
        hm.addScore("Marge",300);
        hm.addScore("Maggie",220);
        hm.addScore("Homer",100);*/
        hm.addScore(name,this.score);      
	}

  @Override
  public void reset() {
    this.score = 0;
  }
    
  /**
   * To get score.
   * @return score
   */
	//@Override
  public Integer getScore() {//**fare private e void***//
    if (steps >= 32 / (int)speed.getSpeed()) {
      score++;
      steps = 0;
    }
    else {
      steps++;
    } 
    return score;
  }
}
