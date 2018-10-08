package view;

import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JTextArea;

import com.sun.glass.events.WindowEvent;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import controller.Control;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import util.Difficulty;
import viewSceneLoader.FXMLPath;

public class LoginWindow extends JFrame {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6237266507746615781L;
	/**
	 * The following fields, in order of declaration, are used to save the width of the screen and the
	 * field gamescreen of control class.
	 */
	public static final int SCREEN_WIDTH = 475;
	private Control gameScreen;
	private JTextField  name = new JTextField(10);
	private JLabel todo = new JLabel("Inserisci il tuo nome:");
	private JButton button = new JButton("invia");
	/**
 	 * Create and manage the window of the game.
	 * @throws IOException 
	 */
	public LoginWindow(Control control){
		
		super("Login");
		gameScreen = control;
		button.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				gameScreen.addToRanking(name.getText());
				System.exit(0);
			}
		});
		setSize(SCREEN_WIDTH, 125);
		setLocation(400, 200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setVisible(true);
		setLayout(new FlowLayout(FlowLayout.LEFT));
		add(todo);
		add(name);
		add(button);
	}
	
	
	public void startGame() {
		gameScreen = new Control();
		addKeyListener(gameScreen);
		add(gameScreen);
		setVisible(true);
		gameScreen.startGame();
	}
	
	
}
