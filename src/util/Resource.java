package util;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * @author Poggi Giovanni
 * 
 * This class manage all images in the "res" folder and prepare it to use in the game.
 */
public class Resource {

	/**
	 * This method manage the upload of the images that the game will use.
	 * 
	 * @param path 
	 * 			path of where the images are saved
	 * @return image that it takes successfully
	 */
	public static BufferedImage getResouceImage(String path) {
		BufferedImage image = null;
		try {
		    image = ImageIO.read(new File(path));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return image;
	}
}
