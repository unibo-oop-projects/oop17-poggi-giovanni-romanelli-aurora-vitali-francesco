package game.speed;

import java.awt.Graphics;

import controller.*;
import controller.game.Control;

/**
 * This class contains the main method and manage game engine.
 * 
 * @author Romanelli Aurora
 *
 */
public class Run implements Runnable {

	
	
	private volatile Thread thread;
	private Control control;
	private Boolean running = true;
	
	
	/**
	 * @param control 
	 * 
	 * 
	 */
	
	
	public Run(Control control) {
		super();
		this.control = control;
	}
	
	public void dead() {
		this.running = false;
	}
	/**
	 * 
	 * 
	 */
	public void stopGame() {
		thread = null;
		/*
		try {
			thread.interrupt();
			thread.join();

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//control.reset();
		*/
	}
	
	@Override
	public void run() {
		int fps = 100;
		long msPerFrame = 1000 * 1000000 / fps;
		long lastTime = 0;
		long elapsed;
		int msSleep;
		int nanoSleep;
		Thread thisThread = Thread.currentThread();
        while (thread == thisThread) {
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
