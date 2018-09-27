package viewSceneLoader;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import util.Difficulty;
import view.GameWindow;

/**
 * @author POGGI GIOVANNI
 *
 */
public class SceneLoader extends Application implements Initializable {

	private Stage primaryStage = new Stage();

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage.setTitle("Dino Runner");
        showGame();
    }
    
    /**
     * 
     */
    @FXML
    private void startGame(){
    	
    	(new GameWindow()).startGame();
    	Stage stage = (Stage) start.getScene().getWindow();
    	stage.close();
    }
    
    /**
     * da attaccare come listener ai bottoni della difficoltà
     */
    @FXML
    private void startFixedGame(Difficulty diff){
    	
    	(new GameWindow()).startFixedGame(diff);
    	Stage stage = (Stage) start.getScene().getWindow();
    	stage.close();
    }

    /**
     * prova eventuale, da farne altri due per i casi
     * 
     */
    @FXML
    private void startEasyGame(){
    	
    	(new GameWindow()).startFixedGame(Difficulty.EASY);
    	Stage stage = (Stage) start.getScene().getWindow();
    	stage.close();
    }
    
    @FXML
    private Button start, howtoplay, highscore;
    /**
     * @throws IOException 
     * 
     */
    @FXML
    private void showGame() throws IOException {
    	templatePane("/viewScenes/Game.fxml");
    	
    }
   
    /**
     * @throws IOException 
     * 
     */
    @FXML
    private void reshowGameScore() throws IOException {
    	showGame();
    	Stage stage = (Stage) scoreBack.getScene().getWindow();
    	stage.close();
    	
    }
    
    /**
     * @throws IOException 
     * 
     */
    @FXML
    private void reshowGameTutorial() throws IOException {
    	showGame();
    	Stage stage = (Stage) tutorialBack.getScene().getWindow();
    	stage.close();
    	
    }
    
    /**
     * 
     * 
     */
    @FXML
    private Button tutorialBack;
    /**
     * 
     * @throws IOException
     */
    @FXML
    private void showHowToPlay() throws IOException {
        templatePane("/viewScenes/HowToPlay.fxml");
        Stage stage = (Stage) howtoplay.getScene().getWindow();
    	stage.close();
    }
    
    /**
     * 
     * 
     */
    @FXML
    private Button scoreBack;
    /**
     * @throws IOException
     */
    @FXML
    private void showHighScore() throws IOException {
    	templatePane("/viewScenes/HighScore.fxml");
    	Stage stage = (Stage) highscore.getScene().getWindow();
    	stage.close();
    }
    
    
    /**
     * @param screen
     * @throws IOException
     */
    public void templatePane(String screen) throws IOException {
    	Parent root;
    	FXMLLoader loader = new FXMLLoader();
        loader.setLocation((getClass().getResource(screen)));
        root = loader.load();
        primaryStage.setScene(new Scene (root));
        primaryStage.show();
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {} 
}