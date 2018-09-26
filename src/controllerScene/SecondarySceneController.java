package controllerScene;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.Pane;
import viewSceneLoader.FXMLPath;

/**
 * @author POGGI GIOVANNI
 * 
 * This class manage the secondary scene (High Score and How To Play) of the game.
 */
public class SecondarySceneController implements Initializable{
	
	@FXML
	private Pane rootPane;
	
	/**
	 * This method open the scene Game when user press the button Back.
	 * 
	 * @param event
	 * 				of the button.
	 * 
	 * @throws IOException
	 * 					is the method fails to load scene.
	 */
	@FXML
	private void pressBack(ActionEvent event) throws IOException {
		this.rootPane.getChildren().clear();
		Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.GAME.getPath()));
		this.rootPane.getChildren().add(root);
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {}
}