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
 * @author Poggi Giovanni
 *
 */
public class GameController implements Initializable{
	
	@FXML
	private Pane rootPane;

	@FXML
	private void pressHighScore(ActionEvent event) throws IOException {
		this.rootPane.getChildren().clear();
		Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.HIGHTSCORE.getPath()));
		this.rootPane.getChildren().add(root);
	}
	
	@FXML
	private void pressStartGame(ActionEvent event) {
		new GameWindow().startGame();
		Button btn = (Button)event.getSource();
		btn.getScene().getWindow().hide();
	}
	
	@FXML
	private void pressHowToPlay(ActionEvent event) throws IOException {
		this.rootPane.getChildren().clear();
		Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.HOWTOPLAY.getPath()));
		this.rootPane.getChildren().add(root);
	}
	
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {}
}