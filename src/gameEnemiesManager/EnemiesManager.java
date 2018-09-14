package gameEnemiesManager;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import util.Resource;

/**
 * @author Giovanni Poggi
 * 
 * This class manage the enemy of the game, create and delete an enemy and draw it 
 */
public class EnemiesManager {
	
	/**
	 * The followng fields, in order of declaration, are used to save two different type of cactus' image,
	 * to save a random number, to save the a list with the enemies and to save the main character.
	 */
	private BufferedImage cactus1;	//image of a type of cactus
	private BufferedImage cactus2;	//image of an another type of cactus
	private Random rand;
	private List<Enemy> enemies;	//list with a enemies
	private MainCharacter mainCharacter;
	
	/**
	 * This constructor prepare a random number, upload two differents type of cactus' image, create an
	 * array list with all enemies, save the main character and create the first enemy. 
	 */
	public EnemiesManager() {
		rand = new Random();
		cactus1 = Resource.getResouceImage("res/cactus1.png");	//upload image of cactus
		cactus2 = Resource.getResouceImage("res/cactus2.png");	//upload image of cactus
		enemies = new ArrayList<Enemy>();
		this.mainCharacter = mainCharacter;
		enemies.add(createEnemy());								//upload an enemies
	}

	/**
	 * This method create an enemy choosing from two different type of enemy.
	 * 
	 * @return the enemy that it has created
	 */
	private Enemy createEnemy() {
		int type = rand.nextInt(2);		//two different type of image of cactus-enemy
		if(type == 0) {
			return new Cactus(mainCharacter, 800, cactus1.getWidth() - 10, cactus1.getHeight() - 10, cactus1);
		} else {
			return new Cactus(mainCharacter, 800, cactus2.getWidth() - 10, cactus2.getHeight() - 10, cactus2);
		}
	}
	
	/**
	 * This class manage the collision between main character and enemies
	 * 
	 * @return true if there's a collision, false otherwise
	 */
	public boolean isCollision() {
		for(Enemy e : enemies) {										//control collision with all enemies
			if (mainCharacter.getBound().intersects(e.getBound())) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * This class reset the game and prepare to create new enemies 
	 */
	public void reset() {
		enemies.clear();			//reset all enemies
		enemies.add(createEnemy());	//create new enemies
	}
	
	
	/**
	 * This class refresh the game and update all elements 
	 */
	public void update() {
		for(Enemy e : enemies) {
			e.update();
		}
		Enemy enemy = enemies.get(0);
		if(enemy.isOutOfScreen()) {
			mainCharacter.upScore();
			enemies.clear();
			enemies.add(createEnemy());
		}
	}
	
	/**
	 * This method draw the environment of the game
	 * 
	 * @param env is the environment of all element of the game
	 */
	public void drawEnvironment(Graphics env) {
		for(Enemy e : enemies) {
			e.drawEnvironment(env);
		}
	}
}
