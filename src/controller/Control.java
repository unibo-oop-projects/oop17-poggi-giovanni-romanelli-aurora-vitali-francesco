package controller;

import game.Speed;
import game.SpeedManager;
import gameEnemiesManager.EnemiesManager;
import gameEnemiesManager.Enemy;
import gameEnvironment.Land;
import gameEnvironment.Sky;
import gameMainCharacter.MainCharacter;

/**
 * Implementation of Controller interface.
 * 
 * @author Aurora
 * 
 */
public class Control implements Controller {

  public final Speed score = new SpeedManager();
  //public Sky clouds = new Sky();
  //public Land land = new Land();
  public EnemiesManager enemy = new EnemiesManager(new MainCharacter());

 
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
    //clouds.update();
    //land.update();
    enemy.update();
    //MainCharacter.update();
  }
 
}
