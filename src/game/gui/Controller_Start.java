package game.gui;

import game.engine.Battle;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;


public class Controller_Start{
	private Stage stage;
	private Scene scene;
	private Parent root;
	@FXML
	private Button easybtn,hardbtn,infobtn;
	@FXML
	ImageView background;
	@FXML
	ImageView myInstructions;
	Image easybg = new Image(getClass().getResourceAsStream("easybg2.jpg"));
	Image hardbg = new Image(getClass().getResourceAsStream("hardbg.png"));
	Image defaultbg = new Image(getClass().getResourceAsStream("background2.png"));
	
	public void easy(ActionEvent event) throws IOException{
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Easy.fxml"));
		root = loader.load();
		Controller_Easy controller_easy = loader.getController();
		controller_easy.initializeBattle();
		/*controller_easy.start();*/
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setFullScreen(true);
		stage.show();
	}
	public void hard(ActionEvent event) throws IOException{
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Hard.fxml"));
		root = loader.load();
		Controller_Hard controller_hard = loader.getController();
		controller_hard.initializeBattle();
		stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setFullScreen(true);
		stage.show();
	}
	public void infop(ActionEvent e){
		if(myInstructions.isVisible()){
			myInstructions.setVisible(false);
		}else{
			myInstructions.setVisible(true);
		}
	}
	public void resize() throws Exception{
		if(easybtn.isHover()){
			easybtn.setScaleX(1.1);
			easybtn.setScaleY(1.1);
			background.setImage(easybg);
		}
		if(hardbtn.isHover()){
			hardbtn.setScaleX(1.1);
			hardbtn.setScaleY(1.1);
			background.setImage(hardbg);
		}
		if(infobtn.isHover()){
			infobtn.setScaleX(1.1);
			infobtn.setScaleY(1.1);
		}
	}
	public void resizeeasy() throws IOException{
		easybtn.setScaleX(1);
		easybtn.setScaleY(1);
		background.setImage(defaultbg);
	}
	public void resizehard() throws IOException{
		hardbtn.setScaleX(1);
		hardbtn.setScaleY(1);
		background.setImage(defaultbg);
	}
	public void resizeinfo() throws IOException{
		infobtn.setScaleX(1);
		infobtn.setScaleY(1);
	}
	
}
