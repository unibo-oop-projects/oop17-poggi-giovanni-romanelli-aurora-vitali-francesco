package game;

import static org.junit.jupiter.api.DynamicTest.stream;

import java.util.*;
import java.util.function.Supplier;
import java.util.stream.*;

import javafx.util.Pair;

public class ScoreManager implements Score {
	
    private Integer score;
    private int steps;
    private SpeedManager speed;
    private List<Pair<String,Integer>> list = new ArrayList<>();
    private List<Integer> tentativo;

    public ScoreManager (SpeedManager speed) {
    	this.score = 0;
		this.steps = 0;
    	this.speed = speed;
    	list.add(new Pair<>("pippo",5));
    	list.add(new Pair<>("giulio",24));
    	list.add(new Pair<>("rorra",2));
    	list.add(new Pair<>("nonno",36));
    	list.add(new Pair<>("ghini",6));
    	this.stampa();
    	
    	
    }
	@Override
	/**
     * @return
     */
    public Integer getFinalScore() {
    	return score;
    }

	@Override
	public List<Pair<String, Integer>> getHighScore() {
		return list;
	}
	
	public void stampa() {
		System.out.println(list);
		tentativo =this.list.stream().map(e->e.getValue()).collect(Collectors.toList());
		System.out.println(list);
		System.out.println(tentativo);
		Collections.sort(tentativo, Comparator.naturalOrder());
		System.out.println(list);
		System.out.println(tentativo);
	}
	
	public void addScore(String name) {
		
		this.list.add(new Pair<String, Integer>(name,score));
	}

	
	/**
     * @return
     */
	@Override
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
