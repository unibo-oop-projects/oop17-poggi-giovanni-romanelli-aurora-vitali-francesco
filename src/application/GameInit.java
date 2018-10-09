package application;

import javafx.application.Application;

/**
 * @author POGGI GIOVANNI
 * This class start the game.
 */
public class GameInit {

    /**
     * This method start the game.
     * @param args
     */
    public static void main(String args[]) {
        Application.launch(view.sceneLoader.SceneLoader.class, args);
    }
}