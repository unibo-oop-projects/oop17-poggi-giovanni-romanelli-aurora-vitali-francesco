package view;

import javax.swing.JFrame;
import view.GameScreen;

/**
 * @author Poggi Giovanni, Francesco Vitali
 *
 * This class create, manage and run the window of the game.   
 */
public class GameWindow extends JFrame implements View {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static final int SCREEN_WIDTH = 600;
	private GameScreen gameScreen;
	
	/**
 	 * 
	 */
	public GameWindow() {
		super("Dino Runner Game");
		setSize(SCREEN_WIDTH, 175);
		setLocation(400, 200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		gameScreen = new GameScreen();
		addKeyListener(gameScreen);
		add(gameScreen);
	}
	
	@Override
	public void startGame() {
		setVisible(true);
		gameScreen.startGame();
	}
	
	public static void main(String args[]) {
		(new GameWindow()).startGame();
	}
}
