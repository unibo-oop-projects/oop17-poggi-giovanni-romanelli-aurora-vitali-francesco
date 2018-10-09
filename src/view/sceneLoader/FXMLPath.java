package view.sceneLoader;

/**
 * @author POGGI GIOVANNI
 * This class create the string path to use to upload the scene of the game.
 */
public enum FXMLPath {

    /**
     * Fields to manage the three panel of the game.
     */
    GAME("Game"), HIGHSCORE("HighScore"), HOWTOPLAY("HowToPlay"), MODE("ChooseMode");

    /**
     * This fields save the generic path of the scene.
     */
    private final String name;
    private final String path = "/view/scenes/";
    private final String extension = ".fxml";

    /**
     * @param nameScene of the scene to upload.
     */
    FXMLPath(final String nameScene) {
        this.name = nameScene;
    }

    /**
     * @return path of the scene to upload.
     */
    public String getPath() {
        return this.path + this.name + this.extension;
    }
}