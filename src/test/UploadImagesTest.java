package test;

import static org.junit.Assert.assertTrue;
import java.awt.image.BufferedImage;
import org.junit.Test;
import util.Resource;

/**
 * @author POGGI GIOVANNI
 * 
 * This Class do some test to upload images of the game.
 *
 */
public class UploadImagesTest {
	
	/**
	 * @param image
	 * 			of the game to try upload.
	 * @return true if the image exist, false otherwise.
	 */
	private boolean tryUpload(BufferedImage image) {
    	if (image != null) {
    		return true;
    	} else {
    		return false;
    	}
	}
	
	/**
     * Test the upload of the images of the game.
     */
    @Test
    public void testUploadingImage() {
    	
    	BufferedImage firstSpriteOfLand = Resource.getResouceImage("res/gameEnvironment/land1.png");
    	BufferedImage secondSpriteOfLand = Resource.getResouceImage("res/gameEnvironment/land2.png");
    	BufferedImage thirdSpriteOfLand = Resource.getResouceImage("res/gameEnvironment/land3.png");
    	BufferedImage cloud = Resource.getResouceImage("res/gameEnvironment/cloud.PNG");
    	BufferedImage cactus1 = Resource.getResouceImage("res/gameEnemiesManager/cactus1.png");
    	BufferedImage cactus2 = Resource.getResouceImage("res/gameEnemiesManager/cactus2.png");
    	
	    assertTrue(tryUpload(firstSpriteOfLand));
	    assertTrue(tryUpload(secondSpriteOfLand));
	    assertTrue(tryUpload(thirdSpriteOfLand));
	    assertTrue(tryUpload(cloud));
	    assertTrue(tryUpload(cactus1));
	    assertTrue(tryUpload(cactus2));
    }
}