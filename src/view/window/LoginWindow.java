package view.window;

import java.io.IOException;
import java.util.concurrent.ThreadFactory;

import javax.swing.JFrame;

import com.sun.org.apache.xalan.internal.xslt.Process;

import application.GameInit;
import controller.game.Control;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import view.sceneLoader.FXMLPath;
import view.sceneLoader.SceneLoader;

/**
 * @author FRANCESCO VITALI
 *
 */
public class LoginWindow extends JFrame {
	
	/**
     * 
     */
    private static final long serialVersionUID = 1L;

	/**
	 * The following fields, in order of declaration, are used to save the width of the screen and the
	 * field gamescreen of control class.
	 */
	public static final int SCREEN_WIDTH = 475;
	private Control control;
	private JTextField text = new JTextField(10);
	private JLabel label = new JLabel("You lose, here write your name: ");
	private JButton savePlayerNameButton = new JButton("Enter");
	private JButton playAgainButton = new JButton("Play again");
	private JButton backToMenuButton = new JButton("Exit");


	/**
 	 * Create and manage the window of the game.
	 * @param control 
	 * @throws IOException 
	 */
	public LoginWindow(Control control){
		
		super("Login");
		this.control = control;
		
		savePlayerNameButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				control.addToRanking(text.getText());
				savePlayerNameButton.setEnabled(false);
			}
		});
		
		playAgainButton.addActionListener(new ActionListener() {
                    
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        control.resetGame();
                        control.startGame();
                    	dispose();
                    }
            });
		
		backToMenuButton.addActionListener(new ActionListener() {
                    
                    @Override
                    public void actionPerformed(ActionEvent e) {
                    	
                    	System.exit(0);
                    	System.out.println("o");
                    }
                });
		
		setSize(SCREEN_WIDTH, 100);
		setLocation(450, 250);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setResizable(false);
		setVisible(true);
		setLayout(new FlowLayout(FlowLayout.CENTER));
		add(label);
		add(text);
		add(savePlayerNameButton);
		add(playAgainButton);
		add(backToMenuButton);
	}
//	
//	
//	public void startGame() {
//		this.control = new Control();
//		addKeyListener(this.control);
//		add(this.control);
//		setVisible(true);
//		this.control.startGame();
//	}
}
