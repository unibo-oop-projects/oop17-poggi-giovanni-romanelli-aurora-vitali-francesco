package controllerScene;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import view.GameWindow;
import viewSceneLoader.FXMLPath;

/**
 * @author POGGI GIOVANNI
 * 
 * This class manage the scene Game of the game.
 */
public class GameController implements Initializable {
	
	/**
	 * Field of the scene's Panel.
	 */
	@FXML
	private Pane rootPane;

	/**
	 * This method open the scene High Score when user press the button High Score.
	 * 
	 * @param event
	 * 				of the button.
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressHighScore(ActionEvent event) throws IOException {
		this.rootPane.getChildren().clear();
		Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.HIGHSCORE.getPath()));
		this.rootPane.getChildren().add(root);
	}
	
	/**
	 * This method open the game when user press the button Start Game.
	 * 
	 * @param event
	 * 				of the button.
	 */
	@FXML
	private void pressStartGame(ActionEvent event) {
		new GameWindow().startGame();
		Button btn = (Button)event.getSource();
		btn.getScene().getWindow().hide();
	}
	
	/**
	 * This method open the scene How To Play when user press the button How To Play.
	 * 
	 * @param event
	 * 				of the button.
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressHowToPlay(ActionEvent event) throws IOException {
		this.rootPane.getChildren().clear();
		Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.HOWTOPLAY.getPath()));
		this.rootPane.getChildren().add(root);
	}
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {}
}