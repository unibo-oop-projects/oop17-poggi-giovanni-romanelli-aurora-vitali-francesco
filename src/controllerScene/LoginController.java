package controllerScene;

import java.io.IOException;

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
	
	@FXML
	private TextField login;
	@FXML
	private Button save;
	
	/**
	 * 
	 * 
	 * @param event
	 * 
	 * @throws IOException
	 */
	@FXML
	private void saveNameOfUser(ActionEvent event) throws IOException {
		String name = login.getText().toString();
	}

}
