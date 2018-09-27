package viewSceneLoader;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

/**
 * @author POGGI GIOVANNI
 *
 */
public class SceneLoader extends Application {

	private Stage primaryStage = new Stage();

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage.setTitle("Dino Runner");
        this.primaryStage.initStyle(StageStyle.TRANSPARENT);
        showGame();
    }
  
    /**
     * @throws IOException 
     * 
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