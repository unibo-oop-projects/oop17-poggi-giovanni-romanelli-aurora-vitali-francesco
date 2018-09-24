package viewSceneLoader;

import java.io.File;
import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.stage.Stage;

/**
 * @author Poggi Giovanni
 *
 */
public class SceneLoader extends Application {

	private Stage primaryStage;
    private static BorderPane rootLayout;

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Dino Runner");
        
//        initRootLayout();
       showGame();
    }

    /**
     * Initializes the root layout.
     */
    public void initRootLayout() {
        try {
            // Load root layout from fxml file.
        	FXMLLoader loader = new FXMLLoader();
            loader.setLocation(new File("res/viewScenes/RootLayout.fxml").toURI().toURL());
            rootLayout = (BorderPane) loader.load();

            // Show the scene containing the root layout.
            Scene scene = new Scene(rootLayout);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * @throws IOException 
     * 
     */
    public void showGame() throws IOException {
    	final Region root;
    	final FXMLLoader loader = new FXMLLoader();
        loader.setLocation((getClass().getResource("/viewScenes/Game.fxml")));
        root = loader.load();
        primaryStage.setScene(new Scene (root));
        primaryStage.show();
    }
    
    /**
     * 
     */
    public void showHowToPlay() {
        Loader.templatePane("res/viewScenes/HowToPlay.fxml");
    }
    
    /**
     * 
     */
    public void showHighScore() {
        Loader.templatePane("res/viewScenes/HighScore.fxml");
    }
    
    
}
