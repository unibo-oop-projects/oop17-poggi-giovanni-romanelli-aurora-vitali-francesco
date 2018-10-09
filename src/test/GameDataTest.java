package test;

import java.util.ArrayList;

import org.junit.Assert;
import org.junit.Test;

import game.score.HighScore;
import game.score.HighScoreManager;


/**
 * @author ROMANELLI AURORA
 *
 */
public class GameDataTest {

	private ArrayList<HighScore> scores;
	HighScoreManager score = new HighScoreManager();
	
	private void initializeList() {
		scores =score.getScores();
	}
	
	
	/**
	 * 
	 */
	@Test
	public void testGameData() {
		initializeList();
		Assert.assertTrue(scores!=null);
	}
}
