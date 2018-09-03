package controller;

import game.ScoreGame;

public class Control implements Controller {
	public final ScoreGame score = new ScoreGame();

	@Override
	public void restart() {
		score.start();

	}

	@Override
	public void dead() {
		score.reset();

	}

}
