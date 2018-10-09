package game.mainCharacter;

import java.applet.Applet;
import java.applet.AudioClip;
// import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioSystem;

import sun.audio.AudioDataStream;
import sun.audio.AudioPlayer;
import sun.audio.AudioStream;
import util.Animation;
import util.Resource;

/**
 * @author FRANCESCO VITALI
 *
 */
public class Trex extends MainCharacter{

    public static final int LAND_POSY = 80;
    public static final double GRAVITY = 0.4;

    private static final int NORMAL_RUN = 0;
    private static final int JUMPING = 1;
    private static final int DOWN_RUN = 2;
    private static final int DEATH = 3;

    private double posY;
    private double posX;
    
    private double fallingSpeed;

    private Rectangle rectBound;

    private int state = NORMAL_RUN;

    private Animation normalRunAnim;
    private Animation downRunAnim;
    private BufferedImage jumpImage;
    private BufferedImage deathImage;

    //private AudioClip jumpSound;
    //private AudioStream jumpSound2;
    //private AudioStream deadSound2;
    //private AudioClip deadSound;
    
    /**
     * 
     */
    public Trex() {
        posX = 50;
        posY = LAND_POSY;
        rectBound = new Rectangle();
        
        try {
        	normalRunAnim = new Animation(90);
			normalRunAnim.addFrame(ImageIO.read(this.getClass().getResourceAsStream("/game/mainCharacter/trex_running1.png")));
			normalRunAnim.addFrame(ImageIO.read(this.getClass().getResourceAsStream("/game/mainCharacter/trex_running2.png")));
			jumpImage = ImageIO.read(this.getClass().getResourceAsStream("/game/mainCharacter/trex_waitANDjump.png"));
			downRunAnim = new Animation(90);
			downRunAnim.addFrame(ImageIO.read(this.getClass().getResourceAsStream("/game/mainCharacter/trex_duck1.png")));
			downRunAnim.addFrame(ImageIO.read(this.getClass().getResourceAsStream("/game/mainCharacter/trex_duck2.png")));
			deathImage = ImageIO.read(this.getClass().getResourceAsStream("/game/mainCharacter/trex_dead.png"));

		} catch (IOException e1) {        	
			System.out.println("Trex .png Error: " + e1.getMessage());
		}
        //normalRunAnim = new Animation(90);
        //normalRunAnim.addFrame(Resource.getResouceImage("res/game/mainCharacter/trex_running1.png"));
        //normalRunAnim.addFrame(Resource.getResouceImage("res/game/mainCharacter/trex_running2.png"));
        //jumpImage = Resource.getResouceImage("res/game/mainCharacter/trex_waitANDjump.png");
        //downRunAnim = new Animation(90);
        //downRunAnim.addFrame(Resource.getResouceImage("res/game/mainCharacter/trex_duck1.png"));
        //downRunAnim.addFrame(Resource.getResouceImage("res/game/mainCharacter/trex_duck2.png"));
        //deathImage = Resource.getResouceImage("res/game/mainCharacter/trex_dead.png");

/*        try {
        	jumpSound2 = new AudioStream(this.getClass().getResourceAsStream("/audio/jump.wav"));
        	deadSound2 = new AudioStream(this.getClass().getResourceAsStream("/audio/dead.wav"));
            jumpSound =  Applet.newAudioClip(new URL("file","","res/audio/jump.wav"));
            deadSound =  Applet.newAudioClip(new URL("file","","res/audio/dead.wav"));
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
        	System.out.println("Audio Error: " + e.getMessage());
		}*/
    }

    /**
     * @param g
     */
    public void draw(Graphics g) {
        switch(state) {
        case NORMAL_RUN:
            g.drawImage(normalRunAnim.getFrame(), (int) posX, (int) posY, null);
            break;
        case JUMPING:
            g.drawImage(jumpImage, (int) posX, (int) posY, null);
            break;
        case DOWN_RUN:
            g.drawImage(downRunAnim.getFrame(), (int) posX, (int) (posY + 20), null);
            break;
        case DEATH:
            g.drawImage(deathImage, (int) posX, (int) posY, null);
            break;
        }
    }

    /**
     * 
     */
    public void update() {
        normalRunAnim.updateFrame();
        downRunAnim.updateFrame();
        if(posY >= LAND_POSY) {
            posY = LAND_POSY;
            if(state != DOWN_RUN) {
                state = NORMAL_RUN;
            }
        } else {
            fallingSpeed += GRAVITY;
            posY += fallingSpeed;
        }
    }

    /**
     * 
     */
    public void jump() {
        if(posY >= LAND_POSY) {
            //if(jumpSound != null) {
                //jumpSound.play();
            	try {
					AudioPlayer.player.start(new AudioStream(this.getClass().getResourceAsStream("/audio/jump.wav")));
				} catch (IOException e) {
					System.out.println("OOO");
				}
            //}
            fallingSpeed = -7.5;
            posY += fallingSpeed;
            state = JUMPING;
        }
    }

    /**
     * @param isDown
     */
    public void down(boolean isDown) {
        if(state == JUMPING) {
            return;
        }
        if(isDown) {
            state = DOWN_RUN;
        } else {
            state = NORMAL_RUN;
        }
    }

    /**
     * @return
     */
    public Rectangle getBound() {
        rectBound = new Rectangle();
        if(state == DOWN_RUN) {
            rectBound.x = (int) posX + 5;
            rectBound.y = (int) posY + 20;
            rectBound.width = downRunAnim.getFrame().getWidth() - 10;
            rectBound.height = downRunAnim.getFrame().getHeight();
        } else {
            rectBound.x = (int) posX + 5;
            rectBound.y = (int) posY;
            rectBound.width = normalRunAnim.getFrame().getWidth() - 10;
            rectBound.height = normalRunAnim.getFrame().getHeight();
        }
        return rectBound;
    }

    /**
     * @param isDeath
     */
    public void dead(boolean isDeath) {
        if(isDeath) {
            //deadSound.play();
        	try {
				AudioPlayer.player.start(new AudioStream(this.getClass().getResourceAsStream("/audio/dead.wav")));
			} catch (IOException e) {
				System.out.println("OOO");
			}
            state = DEATH;
        } else {
            state = NORMAL_RUN;
        }
    }

    /**
     * 
     */
    public void reset() {
        posY = LAND_POSY;
    }
}