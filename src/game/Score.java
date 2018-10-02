package game;

import java.util.List;

import javafx.util.Pair;

public interface Score {
	
	public Integer getFinalScore();
	
	public List<Pair<String, Integer>> getHighScore();

	public Integer getScore();
	
}
