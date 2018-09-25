//CLASSE INUILE?

package game;

import java.awt.Graphics;

import controller.*;

/**
 * This class contains the main method and manage game engine.
 * 
 * @author Romanelli Aurora
 *
 */
public class Run implements Runnable {

	@Override
	public void run() {
	System.out.println("AAAAAAAAAAAAAAA");
	}
	
	/*private Thread thread;
	private boolean isRunning = false; //
	//private Controller control = new Control();
	private SpeedManager speed = new SpeedManager();
	//__START__
	public void startGame() {
		//System.out.println("pippo");
		thread = new Thread(this);
		thread.start();
		isRunning = true;
		//control.start();
	}
	//Spostare!?
	//__STOP__
	
	*//**
	 * 
	 * 
	 *//*
	public void stopGame() {
		try {
			thread.join();
			isRunning = false;
			//control.reset();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	*//**
	 * Method for updating all elements
	 *//*
	public void gameUpdate() {
		//control.update();
		//speed.getSpeed();
		if (gameState == GAME_PLAYING_STATE) {
			clouds.update();
			land.update();
			mainCharacter.update();
			enemiesManager.update();
			if (enemiesManager.isCollision()) {
				mainCharacter.playDeadSound();
				gameState = GAME_OVER_STATE;
				mainCharacter.dead(true);
			}
		}
	}
	
	@Override
	public void run() {
		int fps = 100;
		long msPerFrame = 1000 * 1000000 / fps;
		long lastTime = 0;
		long elapsed;
		
		int msSleep;
		int nanoSleep;

		//long endProcessGame;
		//long lag = 0;
		int i=0;
		while (true) {//isRunning
			gameUpdate();
			//repaint();
			//endProcessGame = System.nanoTime();
			elapsed = (lastTime + msPerFrame - System.nanoTime());
			msSleep = (int) (elapsed / 1000000);
			nanoSleep = (int) (elapsed % 1000000);
			if (msSleep <= 0) {
				lastTime = System.nanoTime();
				continue;
			}
			try {
				Thread.sleep(msSleep, nanoSleep);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			try {
				Thread.sleep(100, nanoSleep);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(i++);
			lastTime = System.nanoTime();
		}
	}

  *//**
   * The main methods that launches the game.
   * 
   * @param arg is unused
   *//*
  public static void main(String[] arg) {
    (new Run()).startGame();
  }
*/
}
