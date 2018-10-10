package controller.game;

import game.enemiesManager.EnemiesManager;
import game.environment.Land;
import game.environment.Sky;
import game.mainCharacter.MainCharacter;
import game.mainCharacter.Trex;
import game.score.RankingManager;
import game.score.ScoreManager;
import game.speed.FixedSpeed;
import game.speed.ProgressiveSpeed;
import game.speed.Run;
import game.speed.SpeedManager;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

import util.Difficulty;
import view.windows.GameOverWindow;
import view.windows.GameWindow;

/**
 * The Control class is the class
 * 
 * @author FRANCESCO VITALI, AURORA ROMANELLI
 */
public class Control extends JPanel implements Controller, KeyListener {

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
  private boolean isKeyPressed;
  private int gameState;
  private Run run;

  /**
   * 
   */
  public Control() {
    run = new Run(this);
    gameState = START_GAME_STATE;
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
  public Control(Difficulty diff) {
    run = new Run(this);
    gameState = START_GAME_STATE;
    mainCharacter = new Trex();
    land = new Land(GameWindow.SCREEN_WIDTH);
    speed = new FixedSpeed(diff);
    score = new ScoreManager(speed);
    enemiesManager = new EnemiesManager(mainCharacter, speed);
    clouds = new Sky(GameWindow.SCREEN_WIDTH);
  }

  @Override
  public void gameStart() {
    run.startGame();
  }

  @Override
  public void gameOver() {
    run.stopGame(); 
  }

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
      }
    }
  }

  @Override
  public void keyPressed(final KeyEvent e) {
    if (!isKeyPressed) {
      isKeyPressed = true;
      
      switch (gameState) {
        case START_GAME_STATE:
          if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            mainCharacter.jump();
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
        default:
          break;
      }
    }
  }
  
  @Override
  public void keyReleased(final KeyEvent e) {
    isKeyPressed = false;
    if (gameState == GAME_PLAYING_STATE && e.getKeyCode() == KeyEvent.VK_DOWN) {
      mainCharacter.down(false);
    }
  }
  
  @Override
  public void keyTyped(final KeyEvent e) {}

  /**
   * @param g
   */
  public void paint(final Graphics g) {
    g.setColor(Color.decode("#f7f7f7"));
    g.fillRect(0, 0, getWidth(), getHeight());
    drawAll(g);
    RankingManager scores = new RankingManager(); // da rivedere
    if (gameState == GAME_PLAYING_STATE) {
      g.setColor(Color.BLACK);
        
      g.drawString("HI: " + scores.getScoreAtPosition(0)
            + "  " + score.getScore(), 500, 20); 
    } else if (gameState == GAME_OVER_STATE) {
      g.setColor(Color.BLUE);
      g.drawString("HI: " + scores.getScoreAtPosition(0)
          + "  " + score.getFinalScore(), 500, 20);

      gameOver();
      new GameOverWindow(this);
    }
  }

  private void drawAll(Graphics g) {
    clouds.drawEnvironment(g);
    land.drawEnvironment(g);
    enemiesManager.drawEnvironment(g);
    mainCharacter.draw(g);
  }

  @Override
  public void gameReset() {
    gameState = GAME_PLAYING_STATE;
    enemiesManager.reset();
    mainCharacter.dead(false);
    mainCharacter.reset();
    speed.reset();
    score.reset();
  }

  @Override
  public void addToRanking(String name) {
    score.addScore(name);
    score.stampa();
  }

}