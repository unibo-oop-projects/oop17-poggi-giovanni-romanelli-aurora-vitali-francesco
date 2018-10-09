package controller.scene;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import util.Difficulty;
import view.sceneLoader.FXMLPath;
import view.window.GameWindow;

/**
 * @author POGGI GIOVANNI
 * 
 * This Class manage the choose of the user of the game's mode.
 */
public class ModeController {
	
	/**
	 * List of Object of the game's scene.
	 */
	@FXML
	private Button back, classic, easy, medium, hard;
	@FXML
	private Pane rootPane;
	
	/**
	 * This method return to the main scene of the game.
	 * 
	 * @param event
	 * 			of the button.
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressBack(ActionEvent event) throws IOException {
		this.rootPane.getChildren().clear();
		Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.GAME.getPath()));
		this.rootPane.getChildren().add(root);
	}
	
	/**
	 * This method start the game in classic mode.
	 * 
	 * @param event
	 * 				of the button.
	 * @throws IOException 
	 */
	@FXML
	private void pressClassic(ActionEvent event) {
		
		Button btn = (Button)event.getSource();
		btn.getScene().getWindow().hide();
		new GameWindow().startGame();
	}
	
	/**
	 * TThis method start the game in easy mode.
	 * 
	 * @param event
	 * 				of the button.
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressEasy(ActionEvent event) throws IOException {
		new GameWindow().startFixedGame(Difficulty.EASY);
		Button btn = (Button)event.getSource();
		btn.getScene().getWindow().hide();
		
	}
	
	/**
	 * This method start the game in medium mode.
	 * 
	 * @param event
	 * 				of the button.
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressMedium(ActionEvent event) throws IOException {
		new GameWindow().startFixedGame(Difficulty.MEDIUM);
		Button btn = (Button)event.getSource();
		btn.getScene().getWindow().hide();
		
	}
	
	/**
	 * This method start the game in hard mode.
	 * 
	 * @param event
	 * 				of the button.
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressHard(ActionEvent event) throws IOException {
		new GameWindow().startFixedGame(Difficulty.HARD);
		Button btn = (Button)event.getSource();
		btn.getScene().getWindow().hide();
		
	}
}