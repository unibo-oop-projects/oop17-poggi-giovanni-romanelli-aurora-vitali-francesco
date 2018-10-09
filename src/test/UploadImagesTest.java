package test;

import static org.junit.Assert.assertTrue;
import java.awt.image.BufferedImage;
import org.junit.Test;
import util.Resource;

/**
 * @author POGGI GIOVANNI
 * This Class do some test to upload images of the game.
 *
 */
public class UploadImagesTest {

    /**
     * @param image of the game to try upload.
     * @return true if the image exist, false otherwise.
     */
    private boolean tryUpload(final BufferedImage image) {
        return image != null;
    }

    /**
     * Test the upload of the images of the game.
     */
    @Test
    public void testUploadingImage() {

        BufferedImage firstSpriteOfLand = Resource.getResouceImage("res/game/environment/land1.png");
        BufferedImage secondSpriteOfLand = Resource.getResouceImage("res/game/environment/land2.png");
        BufferedImage thirdSpriteOfLand = Resource.getResouceImage("res/game/environment/land3.png");
        BufferedImage cloud = Resource.getResouceImage("res/game/environment/cloud.PNG");
        BufferedImage cactus1 = Resource.getResouceImage("res/game/enemiesManager/cactus1.png");
        BufferedImage cactus2 = Resource.getResouceImage("res/game/enemiesManager/cactus2.png");

        assertTrue(tryUpload(firstSpriteOfLand));
        assertTrue(tryUpload(secondSpriteOfLand));
        assertTrue(tryUpload(thirdSpriteOfLand));
        assertTrue(tryUpload(cloud));
        assertTrue(tryUpload(cactus1));
        assertTrue(tryUpload(cactus2));
    }
}