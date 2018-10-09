package game.score;

import java.io.Serializable;

/**
 * @author rorry
 *
 */
public class HighScore implements Serializable {
	private String name;
	  private int score;
	 
	  public HighScore(String n, int c) {
		if(n.length()>10) {
	        name = n.substring(0, 9);
		}else {
			name = n;
		}
	    score = c;
	  }
	 /*
	  public int compareTo(HighScore h) {
	    if(score < h.score) return -1;
	    if(score > h.score) return 1;
	    return 0;
	  }*/
	 
	  public String toString() {
	    return name+" has scored: "+score;
	  }
	  
	  public int getScore() {
		  return score;
	  }
	  

	  public String getName() {
		  return name;
	  }
}
