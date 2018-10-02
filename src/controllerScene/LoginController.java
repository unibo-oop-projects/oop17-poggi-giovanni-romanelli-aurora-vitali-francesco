package controllerScene;

import java.io.IOException;

import game.SpeedManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

/**
 * @author POGGI GIOVANNI
 * 
 * This class manage the name of the user at the end of the game to save high score.
 */
public class LoginController {
	
	/**
	 * Fields to save name of user and button to save the text field.
	 */
	@FXML
	private TextField login;
	@FXML
	private Button save;
	public  String user; 
	
	/**
	 * This method save the name of the user to complete the high score.
	 * 
	 * @param event
	 * 				of the button.
	 * 
	 * @throws IOException
	 * 					if the method fails to save the field.
	 */
	@FXML
	private void saveNameOfUser(ActionEvent event) throws IOException {
		user = login.getText().toString();
	}

	public String getUser() {
		
		return user;
	}
	
	
}