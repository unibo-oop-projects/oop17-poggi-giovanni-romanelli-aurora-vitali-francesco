package view;

import java.io.IOException;
import java.util.concurrent.ThreadFactory;

import javax.swing.JFrame;

import com.sun.org.apache.xalan.internal.xslt.Process;

import Application.GameInit;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import controller.Control;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import viewSceneLoader.FXMLPath;
import viewSceneLoader.SceneLoader;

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
                    	//String[] mainCommand = System.getProperty("sun.java.command").split(" ");
                    	//String java = System.getProperty("java.home") + "/bin/java";
                    	
                    	/*try {
                    		Pane rootPane = new Pane();
							Parent root = FXMLLoader.load(getClass().getResource(FXMLPath.GAME.getPath()));
							rootPane.getChildren().add(root);
						} catch (IOException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}*/
                    	//dispose();
                    	System.exit(0);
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
