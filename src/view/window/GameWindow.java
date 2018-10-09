package view.window;

import java.io.IOException;

import javax.swing.JFrame;

import controller.game.Control;
import controller.scene.ModeController;
import game.speed.Run;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import util.Difficulty;
import view.sceneLoader.FXMLPath;

/**
 * @author POGGI GIOVANNI, FRANCESCO VITALI, AURORA ROMANELLI
 *
 * This class create, manage and run the window of the game.
 */
public class GameWindow extends JFrame implements View {

	/**
	 * Serial version UID o the class GameWindow.
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * The following fields, in order of declaration, are used to
	 * save the width of the screen and the
	 * field gamescreen of control class.
	 */
	public static final int SCREEN_WIDTH = 575;
	private Control gameScreen;
	/**
 	 * Create and manage the window of the game.
	 * @throws IOException
	 */
	public GameWindow(){
		super("Dino Runner Game");
		setSize(SCREEN_WIDTH, 185);
		setLocation(400, 200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
	}

	@Override
	public void startGame() {
		gameScreen = new Control();
		addKeyListener(gameScreen);
		add(gameScreen);
		setVisible(true);
		gameScreen.startGame();
	}

	/**
	 * @param diff
	 */
	@Override
	public void startFixedGame(Difficulty diff) {
		gameScreen = new Control(diff);
		addKeyListener(gameScreen);
		add(gameScreen);
		setVisible(true);
		gameScreen.startGame();
	}
//	
//	public void gameOver() {
//		//this.rootPane.getChildren().clear();
//		//try {
//			//Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.LOGIN.getPath()));
//		//} catch (IOException e) {
//			// TODO Auto-generated catch block
//			//e.printStackTrace();
//		//}
//		//this.rootPane.getChildren().add(root);
//	}
}