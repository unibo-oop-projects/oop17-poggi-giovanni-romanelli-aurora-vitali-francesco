package test;

import org.junit.Test;

import game.ProgressiveSpeed;
import game.SpeedManager;
import gameEnemiesManager.EnemiesManager;
import gameEnvironment.Land;
import gameEnvironment.Sky;
import gameMainCharacter.MainCharacter;
import gameMainCharacter.Trex;
import view.GameWindow;

import static org.junit.Assert.assertTrue;

/**
 * @author POGGI GIOVANNI
 * 
 * This Class do some test for the main objects of the game.
 *
 */
public class CreateObjectTest {	
	    
	    /**
	     * This method check if the field cactus exist or not.
	     * 
	     * @param cactus
	     * 				the enemies of the game.
	     * @return true if the field cactus exist, false otherwise.
	     */
	    public boolean createCactus(EnemiesManager cactus) {
	    	if (cactus != null) {
	    		return true;
	    	} else {
	    		return false;
	    	}
	    }
	    
	    /**
	     * This method check if the field land exist or not.
	     * 
	     * @param land
	     * 			the land of the game.
	     * @return true if the field land exist, false otherwise.
	     */
	    public boolean createLand(Land land) {
	    	if (land != null) {
	    		return true;
	    	} else {
	    		return false;
	    	}
	    }
	    
	    /**
	     * This method check if the field cloud exist or not.
	     * 
	     * @param cloud
	     * 				the cloud of the game in the sky.
	     * @return true if the field cloud exist, false otherwise.
	     */
	    public boolean createCloud(Sky cloud) {
	    	if (cloud != null) {
	    		return true;
	    	} else {
	    		return false;
	    	}
	    }
	    
	    /**
	     * This method check if the field trex exist or not.
	     * 
	     * @param trex
	     * 			mainCharacter of the game.
	     * @return true if the field trex exist, false otherwise.
	     */
	    private boolean createMainCharacter(MainCharacter trex) {
	    	if (trex != null) {
	    		return true;
	    	} else {
	    		return false;
	    	}
		}

	    /**
	     * Test creation of all object of the game.
	     */
	    @Test
	    public void testCreationObject() {
	    	final SpeedManager speed = new ProgressiveSpeed();;
	    	final MainCharacter mainCharacter = new Trex();
	    	final EnemiesManager cactus = new EnemiesManager(mainCharacter, speed);
		    final Sky cloud = new Sky(GameWindow.SCREEN_WIDTH);
		    final Land land = new Land(GameWindow.SCREEN_WIDTH);
		    
		    assertTrue(createCactus(cactus));
	        assertTrue(createMainCharacter(mainCharacter));
	        assertTrue(createLand(land));
	        assertTrue(createCloud(cloud));
	    }
}