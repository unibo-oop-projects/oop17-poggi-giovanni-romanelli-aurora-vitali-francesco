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

	
	
	private Thread thread;
	private Control control;
	
	
	/**
	 * @param control 
	 * 
	 * 
	 */
	
	
	public Run(Control control) {
		super();
		this.control = control;
	}
	/**
	 * 
	 * 
	 */
	public void stopGame() {
		try {
			thread.join();
			//control.reset();
		} catch (InterruptedException e) {
			e.printStackTrace();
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
		while (true) {//isRunning
			control.gameUpdate();
			control.repaint();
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
			lastTime = System.nanoTime();
		}
	}

	/**
	 * 
	 */
	public void startGame() {
		thread = new Thread(this);
		thread.start();		
	}
	
}
