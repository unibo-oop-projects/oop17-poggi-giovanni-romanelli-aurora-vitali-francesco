package viewSceneLoader;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import util.Difficulty;
import view.GameWindow;
import javafx.stage.StageStyle;


/**
 * @author POGGI GIOVANNI
 * 
 * This class start and manage the main scene of the game.
 */
public class SceneLoader extends Application {

	/**
	 * This field is the main stage of the game.
	 */
	private Stage primaryStage = new Stage();

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage.setTitle("Dino Runner");
        this.primaryStage.initStyle(StageStyle.TRANSPARENT);
        showGame();
    }
  
    /**
     * This method open the scene Game when user start the application.
     * 

     */
    /*
    @FXML
    private void startGame(){
    	
    	(new GameWindow()).startGame();
    	Stage stage = (Stage) start.getScene().getWindow();
    	stage.close();
    }
    
    *//**
     * da attaccare come listener ai bottoni della difficoltà
     *//*
    @FXML
    private void startFixedGame(Difficulty diff){
    	
    	(new GameWindow()).startFixedGame(diff);
    	Stage stage = (Stage) start.getScene().getWindow();
    	stage.close();
    }

    *//**
     * prova eventuale, da farne altri due per i casi
     * 
     *//*
    @FXML
    private void startEasyGame(){
    	
    	(new GameWindow()).startFixedGame(Difficulty.EASY);
    	Stage stage = (Stage) start.getScene().getWindow();
    	stage.close();
    }
    
    @FXML
    private Button start, howtoplay, highscore;*/
    /**
     * @throws IOException 
     * 					if the method fails to save the field.
     */
    @FXML
    private void showGame() throws IOException {
    	Parent root;
    	FXMLLoader loader = new FXMLLoader();
        loader.setLocation((getClass().getResource(FXMLPath.GAME.getPath())));
        root = loader.load();
        primaryStage.setScene(new Scene (root));
        primaryStage.show();
    }
}