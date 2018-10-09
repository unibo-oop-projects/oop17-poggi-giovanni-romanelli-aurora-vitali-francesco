package controller.game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

import game.*;
import game.enemiesManager.EnemiesManager;
import game.environment.Land;
import game.environment.Sky;
import game.mainCharacter.MainCharacter;
import game.mainCharacter.Trex;
import game.score.ScoreManager;
import game.speed.FixedSpeed;
import game.speed.ProgressiveSpeed;
import game.speed.Run;
import game.speed.SpeedManager;
import util.Difficulty;
import util.Resource;
import view.window.GameWindow;
import view.window.LoginWindow;


/**
 * @author FRANCESCO VITALI, AURORA ROMANELLI
 *
 */
public class Control extends JPanel implements Controller, KeyListener{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final int GAME_PLAYING_STATE = 0;
	private static final int GAME_OVER_STATE = 1;
	private Land land;
	private MainCharacter mainCharacter;
	private EnemiesManager enemiesManager;
	private SpeedManager speed;
	private ScoreManager score;
	private Sky clouds;
	private boolean isKeyPressed;
	private int gameState = GAME_PLAYING_STATE;
	private Run run = new Run(this);
	

	/**
	 * 
	 */
	public Control() {
		mainCharacter = new Trex();
		land = new Land(GameWindow.SCREEN_WIDTH);
		speed = new ProgressiveSpeed();
		score = new ScoreManager(speed);
		enemiesManager = new EnemiesManager(mainCharacter, speed);
		clouds = new Sky(GameWindow.SCREEN_WIDTH);
	}
	
	/**
	 * @param diff
	 */
	public Control (Difficulty diff) {
		mainCharacter = new Trex();
		land = new Land(GameWindow.SCREEN_WIDTH);
		speed = new FixedSpeed(diff);
		score = new ScoreManager(speed);
		enemiesManager = new EnemiesManager(mainCharacter, speed);
		clouds = new Sky(GameWindow.SCREEN_WIDTH);
	}
	
	

	/**
	 * Method for updating all elements.
	 */
	@Override
	public void gameUpdate() {
		
		if (gameState == GAME_PLAYING_STATE) {
			clouds.update(speed.getSpeed());
			land.update(speed.getSpeed());
			mainCharacter.update();
			enemiesManager.update();
			speed.updateSpeed();
			if (enemiesManager.isCollision()) {
				gameState = GAME_OVER_STATE;
				mainCharacter.dead(true);
				//this.gameOver();
			}
		}
	}

	public void paint(Graphics g) {
		g.setColor(Color.decode("#f7f7f7"));
		g.fillRect(0, 0, getWidth(), getHeight());

		switch (gameState) {
		case GAME_PLAYING_STATE:
		    
			drawAll(g);
			g.setColor(Color.BLACK);
			g.drawString("Hi " + score.getScore(), 500, 20); 
			break;
		case GAME_OVER_STATE:
			
			drawAll(g);
			g.setColor(Color.BLUE);
			g.drawString("Hi " /*+ score.getHightScore*/ + score.getFinalScore(), 500, 20); 

			gameOver();
			
			//resetGame();		//NON FARE PRIMA DI SALVARE IL PUNTEGGIO
			
			new LoginWindow(this);
			//TODO aprire finestra di login e collegarci le linee sottostanti
			/*BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	        System.out.print("Enter String\n");
	        String s="anonimo";
			try {
				s = br.readLine();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			*/
			//score.addScore(s);
			
			//stampa per debug, da mettere nella schermata high score
			//score.stampa();
			
			break;
		default:
			break;
		
		}
	}
	
	/**
	 * @param name
	 */
  public void addToRanking(String name) {
    score.addScore(name);
		score.stampa();
	}
	
	private void drawAll(Graphics g) {
		clouds.drawEnvironment(g);
		land.drawEnvironment(g);
		enemiesManager.drawEnvironment(g);
		mainCharacter.draw(g);
	}
	
	public void startGame() {
		//score.stampa();
		run.startGame();
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if (!isKeyPressed) {
			isKeyPressed = true;
			if (gameState == GAME_PLAYING_STATE) {
				if (e.getKeyCode() == KeyEvent.VK_SPACE) {
					mainCharacter.jump();
				} else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
					mainCharacter.down(true);
				}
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
	
	@Override
	public void gameOver() {
		run.stopGame(); 
	    }

	/**
	 * 
	 */
	public void resetGame() {
		gameState=GAME_PLAYING_STATE;
		enemiesManager.reset();
		mainCharacter.dead(false);
		mainCharacter.reset();
		speed.reset();
		score.reset();
	}

}