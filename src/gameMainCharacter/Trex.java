package gameMainCharacter;

import java.applet.Applet;
import java.applet.AudioClip;
// import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.net.MalformedURLException;
import java.net.URL;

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

    private AudioClip jumpSound;
    private AudioClip deadSound;
    // private AudioClip scoreUpSound;

    /**
     * 
     */
    public Trex() {
        posX = 50;
        posY = LAND_POSY;
        rectBound = new Rectangle();
        normalRunAnim = new Animation(90);
        normalRunAnim.addFrame(Resource.getResouceImage("res/gameMainCharacter/trex_running1.png"));
        normalRunAnim.addFrame(Resource.getResouceImage("res/gameMainCharacter/trex_running2.png"));
        jumpImage = Resource.getResouceImage("res/gameMainCharacter/trex_waitANDjump.png");
        downRunAnim = new Animation(90);
        downRunAnim.addFrame(Resource.getResouceImage("res/gameMainCharacter/trex_duck1.png"));
        downRunAnim.addFrame(Resource.getResouceImage("res/gameMainCharacter/trex_duck2.png"));
        deathImage = Resource.getResouceImage("res/gameMainCharacter/trex_dead.png");

        try {
            jumpSound =  Applet.newAudioClip(new URL("file","","res/audio/jump.wav"));
            deadSound =  Applet.newAudioClip(new URL("file","","res/audio/dead.wav"));
            // scoreUpSound =  Applet.newAudioClip(new URL("file","","res/scoreup.wav"));
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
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
        //              Rectangle bound = getBound();
        //              g.setColor(Color.RED);
        //              g.drawRect(bound.x, bound.y, bound.width, bound.height);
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
            if(jumpSound != null) {
                jumpSound.play();
            }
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
            deadSound.play();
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

//    /**
//     * 
//     */
//    public void playDeadSound() {
//        deadSound.play();
//    }

}