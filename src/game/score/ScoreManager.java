package game.score;

import static org.junit.jupiter.api.DynamicTest.stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.*;

import game.speed.SpeedManager;
import javafx.util.Pair;

public class ScoreManager implements Score {
	
    private Integer score;
    private int steps;
    private SpeedManager speed;
    HighScoreManager hm = new HighScoreManager();
    
    public ScoreManager (SpeedManager speed) {
    	this.score = 0;
		this.steps = 0;
    	this.speed = speed;
    	//this.addScore();
    	//this.stampa();
    	
    	
    }
	//@Override
	/**
     * @return
     */
    public Integer getFinalScore() {
    	return score;
    }

	
	/*list.sort(new Comparator<Pair<String, Integer>>() {
        @Override
        public int compare(Pair<String, Integer> o1, Pair<String, Integer> o2) {
            if (o1.getValue() > o2.getValue()) {
                return -1;
            } else if (o1.getValue().equals(o2.getValue())) {
                return 0; // You can change this to make it then look at the
                          //words alphabetical order
            } else {
                return 1;
            } 
        }
    });
	*/
	
	/*Collections.sort(list, new Comparator<Pair<String, Integer>>() {
	    @Override
	    public int compare(final Pair<String, Integer> o1, final Pair<String, Integer> o2) {
	        // TODO: implement your logic here
	    }
	});
	*/
	public void stampa() {
		System.out.print(hm.getHighscoreString());
		//System.out.print(hm.getScores().toString()+"\n");
		
	}
	
	public void addScore(String name) {
		
        /*hm.addScore("Bart",240);
        hm.addScore("Marge",300);
        hm.addScore("Maggie",220);
        hm.addScore("Homer",100);*/
        hm.addScore(name,this.score);

        
	}

	
	/**
     * @return
     */
	//@Override
    public Integer getScore() {//fare private e void
    	if(steps >=32/(int)speed.getSpeed()) {
    		score++;
        	steps=0;
        }
        else {
        	steps++;
        	}
    	
        return score;
    }

    public void reset() {
    	this.score =0;
    };

}
