package controller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.*;
import java.sql.Array;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

import javax.swing.JPanel;

import controllerScene.LoginController;
import game.*;
import gameEnvironment.Sky;
import gameEnemiesManager.EnemiesManager;
import gameEnvironment.Land;
import gameMainCharacter.MainCharacter;
import gameMainCharacter.Trex;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import util.Difficulty;
import util.Resource;
import view.GameWindow;
import view.LoginWindow;
import viewSceneLoader.FXMLPath;
import viewSceneLoader.SceneLoader;


/**
 * @author Aurora Romanelli, Francesco Vitali
 *
 */
public class Control extends JPanel implements Controller, KeyListener{
	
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
	private ScoreManager score;
	private Sky clouds;
	private Thread thread;
	private boolean isKeyPressed;
	private int gameState = START_GAME_STATE;
	private BufferedImage replayButtonImage;
	private BufferedImage gameOverButtonImage;
	private Run run = new Run(this);
	

	/**
	 * 
	 */
	public Control() {
		mainCharacter = new Trex();
		land = new Land(GameWindow.SCREEN_WIDTH);
		speed = new ProgressiveSpeed();
		score = new ScoreManager(speed);
		replayButtonImage = Resource.getResouceImage("res/viewImages/replay_button.png");
		gameOverButtonImage = Resource.getResouceImage("res/viewImages/gameover_text.png");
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
		replayButtonImage = Resource.getResouceImage("res/viewImages/replay_button.png");
		gameOverButtonImage = Resource.getResouceImage("res/viewImages/gameover_text.png");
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
		case START_GAME_STATE:
			
			drawAll(g);
			break;
		case GAME_PLAYING_STATE:
			drawAll(g);
			g.setColor(Color.BLACK);
			g.drawString("Hi " + score.getScore(), 500, 20); 
			break;
		case GAME_OVER_STATE:
			
			drawAll(g);
			g.setColor(Color.BLUE);
			g.drawString("Hi " + score.getFinalScore(), 500, 20); 
			g.drawImage(gameOverButtonImage, 180, 30, null);
			g.drawImage(replayButtonImage, 263, 50, null);
	
			this.gameOver();
			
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
		}
	}
	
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
	
	@Override
	public void gameOver() {
		run.stopGame(); 
	    }

	/**
	 * 
	 */
	private void resetGame() {
		enemiesManager.reset();
		mainCharacter.dead(false);
		mainCharacter.reset();
		speed.reset();
		score.reset();
	}

}