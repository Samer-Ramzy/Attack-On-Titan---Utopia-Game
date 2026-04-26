package game.gui;

import game.engine.Battle;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.Titan;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.ResourceBundle;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.RadioButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Controller_Hard extends IOException implements Initializable{
	@FXML
	private Label myScore,myTurn,myLanes,myPhase,myResources,dangerLevel_1,dangerLevel_2,dangerLevel_3,dangerLevel_4,dangerLevel_5;
	@FXML
	private Button PiercingCannon, SniperCannon, VolleySpreadCannon,WallTrap,PassTurn;
	private Battle battle;
	@FXML
	private RadioButton LaneSelector1, LaneSelector2, LaneSelector3, LaneSelector4, LaneSelector5;
	@FXML
	private ProgressBar WallHP_1,WallHP_2,WallHP_3,WallHP_4,WallHP_5;
	@FXML
	private AnchorPane myAnchorPane;
	@FXML
	private Label SniperLabel1,SniperLabel2,SniperLabel3,SniperLabel4,SniperLabel5,PiercingLabel1,PiercingLabel2,PiercingLabel3,PiercingLabel4,PiercingLabel5,WallTrapLabel1,WallTrapLabel2,WallTrapLabel3,WallTrapLabel4,WallTrapLabel5,VolleyLabel1,VolleyLabel2,VolleyLabel3,VolleyLabel4,VolleyLabel5;
	ImageView myShop;
	@FXML
	private MediaView Outro;
	@FXML
	private Button returnToMenu;
	@FXML
	private Label finalScoreLabel;
	private Parent root;
	private Stage stage;
	private MediaPlayer mediaplayer;
	private Media media;
	double progress;
	Timeline timeLine;
	private PriorityQueue<Lane> lane;
	private Image ColossalImg1,ColossalImg2,AbnormalImg1,AbnormalImg2,ArmoredImg1,ArmoredImg2;
	private ArrayList<Lane> originallane;
	private PriorityQueue<Titan> mytitans;
	private PriorityQueue<Label> labels;
	private PriorityQueue<ProgressBar> progressbars;
	private PriorityQueue<ImageView> imageviews;
	private int x;
	private int finalscore;
	private static int x1,x2,x3,x4,x5,x6,x7,x8,x9,x10,x11,x12,x13,x14,x15,x16,x17,x18,x19,x20;
	private int spawnDistance;
	public void initializeBattle() throws IOException{
		spawnDistance=50;
		//initialize all labels to 0
		x1 = x2 = x3 = x4 = x5 = x6 = x7 = x8 = x9 = x10 = x11 = x12 =x13=x14=x15=x16=x17=x18=x19=x20=0;
		SniperLabel1.setText(Integer.toString(0));SniperLabel2.setText(Integer.toString(0));
		SniperLabel3.setText(Integer.toString(0));SniperLabel4.setText(Integer.toString(0));SniperLabel5.setText(Integer.toString(0));
		PiercingLabel1.setText(Integer.toString(0));PiercingLabel2.setText(Integer.toString(0));
		PiercingLabel3.setText(Integer.toString(0));PiercingLabel4.setText(Integer.toString(0));
		PiercingLabel5.setText(Integer.toString(0));
		WallTrapLabel1.setText(Integer.toString(0));WallTrapLabel2.setText(Integer.toString(0));
		WallTrapLabel3.setText(Integer.toString(0));WallTrapLabel4.setText(Integer.toString(0));WallTrapLabel5.setText(Integer.toString(0));
		VolleyLabel1.setText(Integer.toString(0));
		VolleyLabel2.setText(Integer.toString(0));VolleyLabel3.setText(Integer.toString(0));
		VolleyLabel4.setText(Integer.toString(0));VolleyLabel5.setText(Integer.toString(0));
		battle = new Battle(1,0,spawnDistance,5,125);
		int x = battle.getScore();
		myScore.setText(Integer.toString(x));
		myTurn.setText(Integer.toString(battle.getNumberOfTurns()));
		myLanes.setText(Integer.toString(battle.getLanes().size()));
		myPhase.setText(battle.getBattlePhase().name());
		myResources.setText(Integer.toString(battle.getResourcesGathered()));
	}
	public void selectLane(ActionEvent e){
		if (LaneSelector1.isSelected()){
			x=1;
		}
		else if (LaneSelector2.isSelected()){
			x=2;
		}
		else if (LaneSelector3.isSelected()){
			x=3;
		}
		else if (LaneSelector4.isSelected()){
			x=4;
		}
		else if (LaneSelector5.isSelected()){
			x=5;
		}
		
	}
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		WallHP_1.setStyle("-fx-accent: #00ff00;");
		WallHP_2.setStyle("-fx-accent: #00ff00;");
		WallHP_3.setStyle("-fx-accent: #00ff00;");
		WallHP_4.setStyle("-fx-accent: #00ff00;");
		WallHP_5.setStyle("-fx-accent: #00ff00;");
	}
	public void pcp (ActionEvent e) throws InsufficientResourcesException, InvalidLaneException, ArrayIndexOutOfBoundsException, NullPointerException{
		originallane = battle.getOriginalLanes();
		try{
			Lane thislane = originallane.get(x-1);
			try{
				battle.purchaseWeapon(1, thislane);
				this.updateLabels();
				if(x==1){
					PiercingLabel1.setText(Integer.toString(x1+=1));
					
				}
				else if(x==2){
					PiercingLabel2.setText(Integer.toString(x2+=1));
				
				}
				else if(x==3){
					PiercingLabel3.setText(Integer.toString(x3+=1));
				
				}
				else if(x==4){
					PiercingLabel4.setText(Integer.toString(x4+=1));
				
				}
				else if(x==5){
					PiercingLabel5.setText(Integer.toString(x5+=1));
				
				}
				
			}catch(InvalidLaneException ILE){
				System.out.println("lane");
				Alert alert = new Alert(Alert.AlertType.WARNING);
				alert.setTitle("Warning");
				alert.setHeaderText("Invalid Lane!");
				alert.setContentText("This lane is destroyed, please select another lane.");
				alert.showAndWait();
			
			}
			catch(InsufficientResourcesException IRE){
				System.out.println("res");
				Alert alert = new Alert(Alert.AlertType.WARNING);
				alert.setTitle("Warning");
				alert.setHeaderText("Insufficient Resources!");
				alert.setContentText("You don't have enough resources to purchase this weapon.");
				alert.showAndWait();
			}
		}catch(ArrayIndexOutOfBoundsException nls){
			Alert alert = new Alert(Alert.AlertType.WARNING);
			alert.setTitle("Warning");
			alert.setHeaderText("No Lane Selected!");
			alert.setContentText("Please select a lane before purchasing a weapon.");
			alert.showAndWait();
		}catch(NullPointerException npe){
			finalScoreLabel.setText("Final Score: "+Integer.toString(finalscore));
			media=new Media("file:///D:/test.mp4");
			mediaplayer=new MediaPlayer(media);
			Outro.setMediaPlayer(mediaplayer);
			Outro.toFront();
			mediaplayer.play();
			timeLine=new Timeline();
			timeLine.getKeyFrames().add(new KeyFrame(Duration.seconds(5),event->{
				returnToMenu.toFront();
				finalScoreLabel.toFront();
			}));
			timeLine.play();
		}
	}
	public void sp(ActionEvent e)throws InsufficientResourcesException, InvalidLaneException, IOException{
	originallane = battle.getOriginalLanes();
	try{
	Lane thislane = originallane.get(x-1);
	try{
	battle.purchaseWeapon(2, thislane);
	this.updateLabels();
	if(x==1){
	SniperLabel1.setText(Integer.toString(x6+=1));
	
	}
	else if(x==2){
	SniperLabel2.setText(Integer.toString(x7+=1));
	
	}
	else if(x==3){
	SniperLabel3.setText(Integer.toString(x8+=1));
	
	}
	else if(x==4){
	SniperLabel4.setText(Integer.toString(x9+=1));
	
	}
	else if(x==5){
	SniperLabel5.setText(Integer.toString(x10+=1));
	
	}
	}
	catch(InvalidLaneException ILE){
	System.out.println("lane");
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("Invalid Lane!");
	alert.setContentText("This lane is destroyed, please select another lane.");
	alert.showAndWait();
	
	}
	catch(InsufficientResourcesException IRE){
	System.out.println("res");
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("Insufficient Resources!");
	alert.setContentText("You don't have enough resources to purchase this weapon.");
	alert.showAndWait();
	}
	}catch(ArrayIndexOutOfBoundsException nls){
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("No Lane Selected!");
	alert.setContentText("Please select a lane before purchasing a weapon.");
	alert.showAndWait();
	}catch(NullPointerException npe){
		finalScoreLabel.setText("Final Score: "+Integer.toString(finalscore));
		media=new Media("file:///D:/test.mp4");
		mediaplayer=new MediaPlayer(media);
		Outro.setMediaPlayer(mediaplayer);
		Outro.toFront();
		mediaplayer.play();
		timeLine=new Timeline();
		timeLine.getKeyFrames().add(new KeyFrame(Duration.seconds(5),event->{
			returnToMenu.toFront();
			finalScoreLabel.toFront();
		}));
		timeLine.play();
	}
	}
	public void vsc(ActionEvent e)throws InsufficientResourcesException, InvalidLaneException, IOException{
	originallane = battle.getOriginalLanes();
	try{
	Lane thislane = originallane.get(x-1);
	try{
	battle.purchaseWeapon(3, thislane);
	this.updateLabels();
	if(x==1){
	VolleyLabel1.setText(Integer.toString(x11+=1));
	
	}
	else if(x==2){
	VolleyLabel2.setText(Integer.toString(x12+=1));
	
	}
	else if(x==3){
	VolleyLabel3.setText(Integer.toString(x13+=1));
	
	}
	else if(x==4){
	VolleyLabel4.setText(Integer.toString(x14+=1));
	
	}
	else if(x==5){
	VolleyLabel5.setText(Integer.toString(x15+=1));
	
	}
	}catch(InvalidLaneException ILE){
	System.out.println("lane");
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("Invalid Lane!");
	alert.setContentText("This lane is destroyed, please select another lane.");
	alert.showAndWait();
	
	}
	catch(InsufficientResourcesException IRE){
	System.out.println("res");
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("Insufficient Resources!");
	alert.setContentText("You don't have enough resources to purchase this weapon.");
	alert.showAndWait();
	}
	}catch(ArrayIndexOutOfBoundsException nls){
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("No Lane Selected!");
	alert.setContentText("Please select a lane before purchasing a weapon.");
	alert.showAndWait();
	}catch(NullPointerException npe){
		finalScoreLabel.setText("Final Score: "+Integer.toString(finalscore));
		media=new Media("file:///D:/test.mp4");
		mediaplayer=new MediaPlayer(media);
		Outro.setMediaPlayer(mediaplayer);
		Outro.toFront();
		mediaplayer.play();
		timeLine=new Timeline();
		timeLine.getKeyFrames().add(new KeyFrame(Duration.seconds(5),event->{
			returnToMenu.toFront();
			finalScoreLabel.toFront();
		}));
		timeLine.play();
	}
	}
	public void wt(ActionEvent e)throws InsufficientResourcesException, InvalidLaneException, IOException{
	originallane = battle.getOriginalLanes();
	try{
	Lane thislane = originallane.get(x-1);
	try{
	battle.purchaseWeapon(4, thislane);
	this.updateLabels();
	if(x==1){
	WallTrapLabel1.setText(Integer.toString(x16+=1));
	
	}
	else if(x==2){
	WallTrapLabel2.setText(Integer.toString(x17+=1));
	
	}
	else if(x==3){
	WallTrapLabel3.setText(Integer.toString(x18+=1));
	
	}
	else if(x==4){
	WallTrapLabel4.setText(Integer.toString(x19+=1));
	
	}
	else if(x==5){
	WallTrapLabel5.setText(Integer.toString(x20+=1));
	
	}
	}catch(InvalidLaneException ILE){
	System.out.println("lane");
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("Invalid Lane!");
	alert.setContentText("This lane is destroyed, please select another lane.");
	alert.showAndWait();
	
	}
	catch(InsufficientResourcesException IRE){
	System.out.println("res");
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("Insufficient Resources!");
	alert.setContentText("You don't have enough resources to purchase this weapon.");
	alert.showAndWait();
	}
	}catch(ArrayIndexOutOfBoundsException nls){
	Alert alert = new Alert(Alert.AlertType.WARNING);
	alert.setTitle("Warning");
	alert.setHeaderText("No Lane Selected!");
	alert.setContentText("Please select a lane before purchasing a weapon.");
	alert.showAndWait();
	}catch(NullPointerException npe){
		finalScoreLabel.setText("Final Score: "+Integer.toString(finalscore));
		media=new Media("file:///D:/test.mp4");
		mediaplayer=new MediaPlayer(media);
		Outro.setMediaPlayer(mediaplayer);
		Outro.toFront();
		mediaplayer.play();
		timeLine=new Timeline();
		timeLine.getKeyFrames().add(new KeyFrame(Duration.seconds(5),event->{
			returnToMenu.toFront();
			finalScoreLabel.toFront();
		}));
		timeLine.play();
	}
	}
	public void passturn(ActionEvent e) throws IOException{
		try{
			battle.passTurn();
			this.updateLabels();
		}catch(NullPointerException npe){
			finalScoreLabel.setText("Final Score: "+Integer.toString(finalscore));
			media=new Media("file:///D:/test.mp4");
			mediaplayer=new MediaPlayer(media);
			Outro.setMediaPlayer(mediaplayer);
			Outro.toFront();
			mediaplayer.play();
			timeLine=new Timeline();
			timeLine.getKeyFrames().add(new KeyFrame(Duration.seconds(5),event->{
				returnToMenu.toFront();
				finalScoreLabel.toFront();
			}));
			timeLine.play();
		}
	
	}
	
	public void updateLabels(){
		originallane = battle.getOriginalLanes();
		Lane thislane;
		myScore.setText("Score: "+Integer.toString(battle.getScore()));
		finalscore=battle.getScore();
		myResources.setText(Integer.toString(battle.getResourcesGathered()));
		myPhase.setText("Phase: "+battle.getBattlePhase().name());
		myTurn.setText("Turn: "+Integer.toString(battle.getNumberOfTurns()));
		myLanes.setText("Lane: "+Integer.toString(battle.getLanes().size()));
		for(int i=0;i<5;i++){
			thislane = originallane.get(i);
			if (i==0){
				WallHP_1.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_1.setText(Integer.toString(thislane.getDangerLevel()));
			}
			else if (i==1){
				WallHP_2.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_2.setText(Integer.toString(thislane.getDangerLevel()));
			}
			else if (i==2){
				WallHP_3.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_3.setText(Integer.toString(thislane.getDangerLevel()));
			}
			else if (i==3){
				WallHP_4.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_4.setText(Integer.toString(thislane.getDangerLevel()));
			}
			else if (i==4){
				WallHP_5.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_5.setText(Integer.toString(thislane.getDangerLevel()));
			}
		}
	}
	
	public void resize() throws Exception{
		if(PiercingCannon.isHover()){
			PiercingCannon.setScaleX(2);
			PiercingCannon.setScaleY(2);
			PiercingCannon.toFront();
		}
		if(SniperCannon.isHover()){
			SniperCannon.setScaleX(2);
			SniperCannon.setScaleY(2);
			SniperCannon.toFront();
		}
		if(VolleySpreadCannon.isHover()){
			VolleySpreadCannon.setScaleX(2);
			VolleySpreadCannon.setScaleY(2);
			VolleySpreadCannon.toFront();
		}
		if(WallTrap.isHover()){
			WallTrap.setScaleX(2);
			WallTrap.setScaleY(2);
			WallTrap.toFront();
		}
	}
	public void resizepc() throws IOException{
		PiercingCannon.setScaleX(1);
		PiercingCannon.setScaleY(1);
	}
	public void resizesc() throws IOException{
		SniperCannon.setScaleX(1);
		SniperCannon.setScaleY(1);
	}
	public void resizevsp() throws IOException{
		VolleySpreadCannon.setScaleX(1);
		VolleySpreadCannon.setScaleY(1);
	}
	public void resizewt() throws IOException{
		WallTrap.setScaleX(1);
		WallTrap.setScaleY(1);
	}
	public void returnToMenu(ActionEvent e) throws IOException{
		mediaplayer.stop();
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Start.fxml"));
		root = loader.load();
		stage = (Stage)((Node)e.getSource()).getScene().getWindow();
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setFullScreen(true);
		stage.show();
	}
	
}