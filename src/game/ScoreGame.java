package game;

public class ScoreGame implements Score {
	public Integer score;

	@Override
	public void reset() {
		score=0;

	}

	@Override
	public void start() {
		// TODO Auto-generated method stub

	}

	@Override
	public Integer getScore() {
		return score;
	}

}
