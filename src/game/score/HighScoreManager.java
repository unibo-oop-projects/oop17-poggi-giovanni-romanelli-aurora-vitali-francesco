package game.score;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

import game.score.HighScore;


/**
 * @author rorry
 *
 */
public class HighScoreManager {
    // An arraylist of the type "score" we will use to work with the scores inside the class
    private ArrayList<HighScore> scores;

    // The name of the file where the highscores will be saved
    private static final String HIGHSCORE_FILE = "/ranking/scores.dat";

    //Initialising an in and outputStream for working with the file
    ObjectOutputStream outputStream = null;
    ObjectInputStream inputStream = null;

    public HighScoreManager() {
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
        //loadScoreFile();
        scores.add(new HighScore(name, score));
        sort();
        if(scores.size()==11) {
        	scores.remove(10);
        }
        updateScoreFile();
}
    
    public void loadScoreFile() {
        try {
        	
        	inputStream = new ObjectInputStream(this.getClass().getResourceAsStream(HIGHSCORE_FILE));
            scores = (ArrayList<HighScore>) inputStream.readObject();
        	
        } catch (FileNotFoundException e) {
            System.out.println("[Laad] FNF Error: " + e.getMessage());
        } catch (IOException e) {
            //System.out.println("[Laad] IO Error11: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("[Laad] CNF Error: " + e.getMessage());
        } finally {
            try {
                if (outputStream != null) {
                    outputStream.flush();
                    outputStream.close();
                }
            } catch (IOException e) {
                System.out.println("[Laad] IO Error2: " + e.getMessage());
            }
        }
}
    
    public void updateScoreFile() {
        try {
            outputStream = new ObjectOutputStream(new FileOutputStream(new File(HIGHSCORE_FILE)));
            outputStream.writeObject(scores);
        } catch (FileNotFoundException e) {
            System.out.println("[Update] FNF Error: " + e.getMessage() + ",the program will try and make a new file");
        } catch (IOException e) {
            System.out.println("[Update] IO Error3: " + e.getMessage());
        } finally {
            try {
                if (outputStream != null) {
                    outputStream.flush();
                    outputStream.close();
                }
            } catch (IOException e) {
                System.out.println("[Update] Error: " + e.getMessage());
            }
        }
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
    	return scores.get(i).getScore();
    }
    
    public void clear() {
    	try {
            outputStream = new ObjectOutputStream(new FileOutputStream(HIGHSCORE_FILE));
            outputStream.reset();
        } catch (FileNotFoundException e) {
            System.out.println("[Update] FNF Error: " + e.getMessage() + ",the program will try and make a new file");
        } catch (IOException e) {
            System.out.println("[Update] IO Error3: " + e.getMessage());
        } finally {
            try {
                if (outputStream != null) {
                    outputStream.flush();
                    outputStream.close();
                }
            } catch (IOException e) {
                System.out.println("[Update] Error: " + e.getMessage());
            }
        }
    }
    
}
