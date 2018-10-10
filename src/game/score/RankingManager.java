package game.score;


import game.score.HighScore;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author ROMANELLI AURORA
 *
 */
public class RankingManager {
    // An arraylist of the type "score" we will use to work with the scores inside the class
    private ArrayList<HighScore> scores;

    // The name of the file where the highscores will be saved
    private static final String HIGHSCORE_FILE = "scores.dat";
    
    //Initialising an in and outputStream for working with the file
    ObjectOutputStream outputStream = null;
    ObjectInputStream inputStream = null;

    public RankingManager() {
        //initialising the scores-arraylist
        scores = new ArrayList<HighScore>();
        loadScoreFile();
    }
    
    public ArrayList<HighScore> getScores() {
        loadScoreFile();
        
        return scores;
    }
    
    private void sort() {
        ScoreComparator comparator = new ScoreComparator();
        Collections.sort(scores, comparator);
    }
    
    public void addScore(String name, int score) {
        scores.add(new HighScore(name, score));
        sort();
        if(scores.size()==11) {
        	scores.remove(10);
        }
        updateScoreFile();
}

    
    /**
     * @return
     */
    public String getHighscoreString() {
        String highscoreString = "";
        int max = 10;

        ArrayList<HighScore> scores;
        scores = getScores();

        int i = 0;
        int x = scores.size();
        if (x > max) {
            x = max;
        }
        while (i < x) {
            highscoreString +=(i + 1) + ".\t" + scores.get(i).getScore() + "\t\t" + scores.get(i).getName() + "\n";
            i++;
        }
        return highscoreString;
}
    
    /**
     * @param i
     * @return
     */
    public String getNameAtPosition(int i) {
    	return scores.get(i).getName();
    }
    
    /**
     * @param i
     * @return
     */
    public int getScoreAtPosition(int i) {
        if (!scores.isEmpty()) {
    	return scores.get(i).getScore();
        }else {
            return 0;
        }
    	
    }
    
    public void clear() { //per test
    	String jarPath = "";
        String completePath = "";
        try {
            jarPath = URLDecoder.decode(getClass().getProtectionDomain().getCodeSource().getLocation().getPath(), "UTF-8");
        } catch (UnsupportedEncodingException e1) {
            e1.printStackTrace();
        }
        completePath = jarPath.substring(0, jarPath.lastIndexOf("/")) 
                + sp + HIGHSCORE_FILE;
        File f = new File(completePath);
        if (f.exists()){
            try {
                f.delete();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public boolean isPresent() {
    	String jarPath = "";
        String completePath = "";
        try {
            jarPath = URLDecoder.decode(getClass().getProtectionDomain().getCodeSource().getLocation().getPath(), "UTF-8");
        } catch (UnsupportedEncodingException e1) {
            e1.printStackTrace();
        }
        completePath = jarPath.substring(0, jarPath.lastIndexOf("/")) 
                + sp + HIGHSCORE_FILE;
        File f = new File(completePath);
        return f.exists();
    }
    
    private String sp = File.separator;
    
    private void updateScoreFile() {
                     
                    // store data into this array
                     
                    String jarPath = "";
                    //System.out.println("Writing data...");
                    try {
                        jarPath = URLDecoder.decode(getClass().getProtectionDomain().getCodeSource().getLocation().getPath(), "UTF-8");
                        //System.out.println(jarPath); 
                                    //it's the universal approach, working not only in Eclipse as project, but also as JAR.
                                    //returning "/d:/somefolder/My.jar". Note it's a URL with "/", not with Windows File seperator "\\". 
                    } catch (UnsupportedEncodingException e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                    }
                                   // construct a File within the same folder of this jar, or of this class. 
                    String completePath = jarPath.substring(0, jarPath.lastIndexOf("/")) 
                            + sp + HIGHSCORE_FILE;
     
                                   //Note: here we have an URL, so it contains only "/". To extract the parent 
                                   //folder path we use "lastIndexOf("/")".
                                   //but, for constructing a File path, we use File.seperator of each platform. 
                    File f = new File(completePath);
                    try {
                        if (f.exists() || f.createNewFile()) {
                            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(f));
                            out.writeObject(scores);
                            out.close();
                        }
                         
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                     
                }
                 
                private void loadScoreFile() {
                        //System.out.println("Reading data...");
                        String jarPath = "";
                        String completePath = "";
                        try {
                            jarPath = URLDecoder.decode(getClass().getProtectionDomain().getCodeSource().getLocation().getPath(), "UTF-8");
                           //System.out.println(jarPath); 
     
                        } catch (UnsupportedEncodingException e1) {
                            // TODO Auto-generated catch block
                            e1.printStackTrace();
                        }
                        completePath = jarPath.substring(0, jarPath.lastIndexOf("/")) 
                                + sp + HIGHSCORE_FILE;
                        File f = new File(completePath);
                        if (f.exists()){
                            //System.out.println("File exists. ");
                            //System.out.println("Absolute path: " + f.getAbsolutePath());
                            //System.out.println("Path: " + f.getPath());
                            try {
                                ObjectInputStream in = new ObjectInputStream(new FileInputStream(f));
                                
                                scores =(ArrayList<HighScore>) in.readObject();
                                 
                                //read data from this object.
                                 
                                in.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } else {
                            //System.out.println("File doesn't exist, or the path " + completePath + " is wrong. ");
                            this.updateScoreFile();
                        }
                    }
    
}
