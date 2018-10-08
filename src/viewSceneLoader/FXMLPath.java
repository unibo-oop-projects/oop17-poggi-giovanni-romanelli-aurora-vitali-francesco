package viewSceneLoader;

/**
 * @author POGGI GIOVANNI
 * 
 * This class create the string path to use to upload the scene of the game.
 */
public enum FXMLPath {
	
	/**
	 * String to manage the three panel of the game.
	 */
	GAME("Game"),HIGHSCORE("HighScore"),HOWTOPLAY("HowToPlay"),MODE("ChooseMode"),LOGIN("Login");
	
	private final String name;
	private final String path = "/viewScenes/";
	private final String extension = ".fxml";

	/**
	 * @param name
	 * 			of the scene to upload.
	 */
	private FXMLPath(final String nameScene) {
		this.name=nameScene;
	}
	
	/**
	 * @return path of the scene to upload.
	 */
	public String getPath() {
		return this.path+this.name+this.extension;
	}
}
