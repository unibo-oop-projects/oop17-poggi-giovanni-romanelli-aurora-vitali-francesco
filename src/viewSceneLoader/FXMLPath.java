package viewSceneLoader;

public enum FXMLPath {
	
	GAME("Game"),HIGHTSCORE("HighScore"),HOWTOPLAY("HowToPlay");
	
	private final String name;
	private final String path = "/viewScenes/";
	private final String extension = ".fxml";

	private FXMLPath(final String path) {
		this.name=path;
	}
	
	public String getPath() {
		return this.path+this.name+this.extension;
	}
}
