package viewSceneLoader;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import view.GameWindow;

/**
 * @author Poggi Giovanni
 *
 */
public class SceneLoader extends Application {

	private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Dino Runner");
        showGame();
    }
    
    /**
     * 
     */
    @FXML
    public void startGame(){
    	(new GameWindow()).startGame();
    }

    @FXML
    private Button start, howtoplay, highscore;
    /**
     * @throws IOException 
     * 
     */
    @FXML
    public void showGame() throws IOException {
    	templatePane("/viewScenes/Game.fxml");
    }
    
    /**
     * 
     * 
     */
    @FXML
    private Button back;
    /**
     * @param event 
     * @throws IOException
     */
    @FXML
    public void showHowToPlay() throws IOException {
        templatePane("/viewScenes/HowToPlay.fxml");
    }
    
    /**
     * 
     * 
     */
    @FXML
    private Button score;
    /**
     * @throws IOException
     */
    @FXML
    public void showHighScore() throws IOException {
        templatePane("/viewScenes/HighScore.fxml");
    }
    
    /**
     * @param screen
     * @throws IOException
     */
    public void templatePane(String screen) throws IOException {
    	final Region root;
    	final FXMLLoader loader = new FXMLLoader();
        loader.setLocation((getClass().getResource(screen)));
        root = loader.load();
        primaryStage.setScene(new Scene (root));
        primaryStage.show();
    }
}
