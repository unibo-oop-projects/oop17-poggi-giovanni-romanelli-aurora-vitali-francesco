package viewController;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import view.GameWindow;
import viewSceneLoader.SceneLoader;

/**
 * @author Poggi Giovanni
 *
 */
public class GameImpl implements Initializable {
	
    /**
     * 
     */
    @FXML
    public void showGame(){
    	SceneLoader.showGame();
    }
    
    /**
     * 
     */
    @FXML
    public void startGame(){
    	(new GameWindow()).startGame();
    }
    
    /**
     * 
     */
    @FXML
    public void showHowToPlay() {
    	SceneLoader.showHowToPlay();
    }
    
    /**
     * 
     */
    @FXML
    public void showHighScore() {
    	SceneLoader.showHighScore();
    }
       
    @Override
    public void initialize(URL url, ResourceBundle rb) {
 
    }    
}