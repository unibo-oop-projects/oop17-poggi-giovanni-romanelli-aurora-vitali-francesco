/*package controller;

import game.Speed;
import game.SpeedManager;
import gameEnemiesManager.EnemiesManager;
import gameEnemiesManager.Enemy;
import gameEnvironment.Land;
import gameEnvironment.Sky;
import gameMainCharacter.MainCharacter;
import gameMainCharacter.Trex;
import view.GameWindow;

/**
 * Implementation of Controller interface.
 * 
 * @author Aurora
 * 
 */
/*public class Control implements Controller {

  public final Speed score = new SpeedManager();
  public Sky clouds = new Sky(GameWindow.SCREEN_WIDTH);
  public Land land = new Land(GameWindow.SCREEN_WIDTH);
  public MainCharacter mainCharacter = new Trex();
  public EnemiesManager enemy = new EnemiesManager(mainCharacter);

 
  @Override
public void start() {
    score.start();
  }

  @Override
public void gameOver() {
    score.reset();
    enemy.reset();

  }

  @Override
public void update() {
    clouds.update();
    land.update();
    enemy.update();
    mainCharacter.update();
  }
 
}
*/

package controller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

import com.sun.prism.shader.DrawCircle_Color_AlphaTest_Loader;

import game.SpeedManager;
import gameEnvironment.Sky;
import gameEnemiesManager.EnemiesManager;
import gameEnvironment.Land;
import gameMainCharacter.MainCharacter;
import gameMainCharacter.Trex;
import util.Resource;
import view.GameWindow;
import view.View;

/**
 * @author Aurora Romanelli, Francesco Vitali, Giovanni Poggi
 *
 */
public class Control extends JPanel implements Runnable, KeyListener, View {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final int START_GAME_STATE = 0;
	private static final int GAME_PLAYING_STATE = 1;
	private static final int GAME_OVER_STATE = 2;
	private Land land;
	private MainCharacter mainCharacter;
	private EnemiesManager enemiesManager;
	private SpeedManager speed;
	private Sky clouds;
	private Thread thread;
	private boolean isKeyPressed;
	private int gameState = START_GAME_STATE;
	private BufferedImage replayButtonImage;
	private BufferedImage gameOverButtonImage;

	/**
	 * 
	 */
	public Control() {
		mainCharacter = new Trex();
		land = new Land(GameWindow.SCREEN_WIDTH);
		speed = new SpeedManager();
		replayButtonImage = Resource.getResouceImage("res/viewImages/replay_button.png");
		gameOverButtonImage = Resource.getResouceImage("res/viewImages/gameover_text.png");
		enemiesManager = new EnemiesManager(mainCharacter, speed);
		clouds = new Sky(GameWindow.SCREEN_WIDTH);
	}
	
	@Override
	public void startGame() {
		thread = new Thread(this);
		thread.start();
	}

	/**
	 * 
	 */
	public void gameUpdate() {
		
		if (gameState == GAME_PLAYING_STATE) {
			System.out.println("update");
			clouds.update(speed.getSpeed());
			land.update(speed.getSpeed());
			mainCharacter.update();
			enemiesManager.update();
			speed.calculateSpeed();
			if (enemiesManager.isCollision()) {
				gameState = GAME_OVER_STATE;
				mainCharacter.dead(true);
			}
		}
	}

	public void paint(Graphics g) {
		g.setColor(Color.decode("#f7f7f7"));
		g.fillRect(0, 0, getWidth(), getHeight());

		switch (gameState) {
		case START_GAME_STATE:
			drawAll(g);
			break;
		case GAME_PLAYING_STATE:
			drawAll(g);
			g.setColor(Color.BLACK);
			g.drawString("Hi " + speed.getScore(), 500, 20); 
			break;
		case GAME_OVER_STATE:
			drawAll(g);
			g.setColor(Color.BLUE);
			g.drawString("Hi " + speed.getFinalScore(), 500, 20); 
			g.drawImage(gameOverButtonImage, 180, 30, null);
			g.drawImage(replayButtonImage, 263, 50, null);
			break;
		}
	}
	
	private void drawAll(Graphics g) {
		clouds.drawEnvironment(g);
		land.drawEnvironment(g);
		enemiesManager.drawEnvironment(g);
		mainCharacter.draw(g);
	}

	@Override
	public void run() {

		int fps = 100;
		long msPerFrame = 1000 * 1000000 / fps;
		long lastTime = 0;
		long elapsed;
		int msSleep;
		int nanoSleep;

		while (true) {
			gameUpdate();
			repaint();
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

	@Override
	public void keyPressed(KeyEvent e) {
		if (!isKeyPressed) {
			isKeyPressed = true;
			switch (gameState) {
			case START_GAME_STATE:
				if (e.getKeyCode() == KeyEvent.VK_SPACE) {
					gameState = GAME_PLAYING_STATE;
				}
				break;
			case GAME_PLAYING_STATE:
				if (e.getKeyCode() == KeyEvent.VK_SPACE) {
					mainCharacter.jump();
				} else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
					mainCharacter.down(true);
				}
				break;
			case GAME_OVER_STATE:
				if (e.getKeyCode() == KeyEvent.VK_SPACE) {
					gameState = GAME_PLAYING_STATE;
					resetGame();
				}
				break;

			}
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		isKeyPressed = false;
		if (gameState == GAME_PLAYING_STATE) {
			if (e.getKeyCode() == KeyEvent.VK_DOWN) {
				mainCharacter.down(false);
			}
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {}

	/**
	 * 
	 */
	private void resetGame() {
		enemiesManager.reset();
		mainCharacter.dead(false);
		mainCharacter.reset();
		speed.reset();
	}
}