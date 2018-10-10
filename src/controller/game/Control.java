package controller.game;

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

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

import util.Difficulty;
import view.window.GameWindow;
import view.window.LoginWindow;

/**
 * Link the model part of code to view one.
 * 
 * @author FRANCESCO VITALI, AURORA ROMANELLI
 *
 */
public class Control extends JPanel implements Controller, KeyListener {

  private static final long serialVersionUID = 1L;
  private static final int GAME_PLAYING_STATE = 0;
  private static final int GAME_OVER_STATE = 1;
  private final Land land;
  private final MainCharacter mainCharacter;
  private final EnemiesManager enemiesManager;
  private final SpeedManager speed;
  private final ScoreManager score;
  private final Sky clouds;
  private final Run run = new Run(this);
  private boolean isKeyPressed;
  private int gameState = GAME_PLAYING_STATE;
  

  /**
   * Constructor.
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
   * Constructor.
   * @param diff 
   */

  public Control(final Difficulty diff) {
    mainCharacter = new Trex();
    land = new Land(GameWindow.SCREEN_WIDTH);
    speed = new FixedSpeed(diff);
    score = new ScoreManager(speed);
    enemiesManager = new EnemiesManager(mainCharacter, speed);
    clouds = new Sky(GameWindow.SCREEN_WIDTH);
  }
  
  @Override 
  public void startGame() {
    run.startGame();
  }
  
  @Override
  public void gameOver() {
    run.stopGame(); 
  }

  @Override
  public void resetGame() {
    gameState = GAME_PLAYING_STATE;
    enemiesManager.reset();
    mainCharacter.dead(false);
    mainCharacter.reset();
    speed.reset();
    score.reset();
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
  public void paint(final Graphics g) {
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
        new LoginWindow(this);
        break;
      default:
        break;
    }
  }

  public void addToRanking(final String name) {
    score.addScore(name);
    score.stampa();
  }

  @Override
  public void keyPressed(final KeyEvent e) {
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
    public void keyReleased(final KeyEvent e) {
    isKeyPressed = false;
    if (gameState == GAME_PLAYING_STATE) {
      if (e.getKeyCode() == KeyEvent.VK_DOWN) {
        mainCharacter.down(false);
      }
    }
  }

  @Override
  public void keyTyped(final KeyEvent e) {}

  private void drawAll(final Graphics g) {
    clouds.drawEnvironment(g);
    land.drawEnvironment(g);
    enemiesManager.drawEnvironment(g);
    mainCharacter.draw(g);
  }

}