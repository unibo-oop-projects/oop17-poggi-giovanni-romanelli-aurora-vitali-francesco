package view;

import javax.swing.JFrame;

import controller.Control;

/**
 * @author Poggi Giovanni, Francesco Vitali
 *
 * This class create, manage and run the window of the game.   
 */
public class GameWindow extends JFrame implements View {
	
	/**
	 * Serial version UID o the class GameWindow.
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * The following fields, in order of declaration, are used to save the width of the screen and the
	 * field gamescreen of control class.
	 * 
	 */
	public static final int SCREEN_WIDTH = 575;
	private Control gameScreen;
	
	/**
 	 * Create and manage the window of the game.
	 */
	public GameWindow() {
		super("Dino Runner Game");
		setSize(SCREEN_WIDTH, 175);
		setLocation(400, 200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		gameScreen = new Control();
		addKeyListener(gameScreen);
		add(gameScreen);
	}
	
	@Override
	public void startGame() {
		setVisible(true);
		gameScreen.startGame();
	}
	
	/**
	 * The main that start the game.
	 * 
	 * @param args
	 */
	public static void main(String args[]) {
		//javafx.application.Application.launch(viewSceneLoader.SceneLoader.class, args);
		(new GameWindow()).startGame();
	}
}
