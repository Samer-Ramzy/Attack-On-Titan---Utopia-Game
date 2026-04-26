package game.gui;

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
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;
import game.engine.Battle;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.Titan;

public class Controller_Easy extends Exception implements Initializable{
	
	@FXML
	private Label myScore,myTurn,myLanes,myPhase,myResources,dangerLevel_1,dangerLevel_2,dangerLevel_3;
	@FXML
	private Button PiercingCannon, SniperCannon, VolleySpreadCannon,WallTrap,PassTurn;
	private Battle battle;
	@FXML
	private AnchorPane myAnchorPane;
	@FXML
	private RadioButton LaneSelector1, LaneSelector2, LaneSelector3;
	@FXML
	private ProgressBar WallHP_1,WallHP_2,WallHP_3;
	//Weapon Labels
	@FXML
	private Label SniperLabel1,SniperLabel2,SniperLabel3,PiercingLabel1,PiercingLabel2,PiercingLabel3,WallTrapLabel1,WallTrapLabel2,WallTrapLabel3,VolleyLabel1,VolleyLabel2,VolleyLabel3;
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
	private int finalscore;
	Timeline timeLine;
	ImageView myShop;
	double progress;
	private Image ColossalImg1,ColossalImg2,AbnormalImg1,AbnormalImg2,ArmoredImg1,ArmoredImg2;
	private ArrayList<Lane> originallane;
	private PriorityQueue<Titan> mytitans;
	private PriorityQueue<Label> pqlabels;
	private PriorityQueue<ProgressBar> pqprogressbars;
	private PriorityQueue<ImageView> pqimageviews;
	private int x;
	private static int x1,x2,x3,x4,x5,x6,x7,x8,x9,x10,x11,x12;
	private int spawnDistance;
	public void initializeBattle() throws IOException{
		/*FXMLLoader loader = new FXMLLoader(getClass().getResource("Easy.fxml"));
		myAnchorPane = loader.load();*/
		//Initialize titan images
		/*AbnormalImg1= new Image(getClass().getResourceAsStream("AbnormalTitan1.png"));
		ArmoredImg1= new Image(getClass().getResourceAsStream("ArmoredTitan1.png"));
		ColossalImg1= new Image(getClass().getResourceAsStream("Colossal1.png"));*/
		FXMLLoader loader = new FXMLLoader(getClass().getResource("Easy.fxml"));
		myAnchorPane = loader.load();
		spawnDistance=50;
		//initialize all labels to 0
		x1 = x2 = x3 = x4 = x5 = x6 = x7 = x8 = x9 = x10 = x11 = x12 = 0;
		SniperLabel1.setText(Integer.toString(0));SniperLabel2.setText(Integer.toString(0));SniperLabel3.setText(Integer.toString(0));PiercingLabel1.setText(Integer.toString(0));PiercingLabel2.setText(Integer.toString(0));PiercingLabel3.setText(Integer.toString(0));WallTrapLabel1.setText(Integer.toString(0));WallTrapLabel2.setText(Integer.toString(0));WallTrapLabel3.setText(Integer.toString(0));VolleyLabel1.setText(Integer.toString(0));VolleyLabel2.setText(Integer.toString(0));VolleyLabel3.setText(Integer.toString(0));
		battle = new Battle(1,0,spawnDistance,3,250);
		int x = battle.getScore();
		myScore.setText("Score: "+Integer.toString(x));
		myTurn.setText("Turn: "+Integer.toString(battle.getNumberOfTurns()));
		myLanes.setText("Lanes: "+Integer.toString(battle.getLanes().size()));
		myPhase.setText("Phase: "+battle.getBattlePhase().name());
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
		
	}
	@Override
	public void initialize(URL location, ResourceBundle resources) {
		WallHP_1.setStyle("-fx-accent: #00ff00;");
		WallHP_2.setStyle("-fx-accent: #00ff00;");
		WallHP_3.setStyle("-fx-accent: #00ff00;");
	}

	public void pcp (ActionEvent e) throws InsufficientResourcesException, InvalidLaneException, IOException{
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
			media=new Media("file:///C:/Users/samer/Desktop/test.mp4");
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
				/*this.updateTitanLabels();
				this.addVars();*/
				this.updateLabels();
				if(x==1){
					SniperLabel1.setText(Integer.toString(x4+=1));
					
				}
				else if(x==2){
					SniperLabel2.setText(Integer.toString(x5+=1));
					
				}
				else if(x==3){
					SniperLabel3.setText(Integer.toString(x6+=1));
					
				}
			}catch(InvalidLaneException ILE){
				Alert alert = new Alert(Alert.AlertType.WARNING);
				alert.setTitle("Warning");
				alert.setHeaderText("Invalid Lane!");
				alert.setContentText("This lane is destroyed, please select another lane.");
				alert.showAndWait();
		
			}
			catch(InsufficientResourcesException IRE){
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
			media=new Media("file:///C:/Users/samer/Desktop/test.mp4");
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
					VolleyLabel1.setText(Integer.toString(x7+=1));
					
				}
				else if(x==2){
					VolleyLabel2.setText(Integer.toString(x8+=1));
					
				}
				else if(x==3){
					VolleyLabel3.setText(Integer.toString(x9+=1));
					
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
			media=new Media("file:///C:/Users/samer/Desktop/test.mp4");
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
					WallTrapLabel1.setText(Integer.toString(x10+=1));
					
				}
				else if(x==2){
					WallTrapLabel2.setText(Integer.toString(x11+=1));
					
				}
				else if(x==3){
					WallTrapLabel3.setText(Integer.toString(x12+=1));
					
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
			media=new Media("file:///C:/Users/samer/Desktop/test.mp4");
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
			media=new Media("file:///C:/Users/samer/Desktop/test.mp4");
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
	
	public void addLabels(){
		Lane mostDangerLane = battle.getLanes().peek();
		int i;
		for (i=0;i<originallane.size();i++){
			if(originallane.get(i)==mostDangerLane)
				break;
		}
		PriorityQueue<Titan> editedTitan = mostDangerLane.getTitans();
		while(!editedTitan.isEmpty()){
			if(editedTitan.peek().getDistanceFromBase()==spawnDistance){
				Titan mytitan = editedTitan.peek();
				Label label = new Label("Height: "+Integer.toString(mytitan.getHeightInMeters()) + "\n"+
						"Distance: "+Integer.toString(mytitan.getDistance())+"\n"+
						"Speed: "+Integer.toString(mytitan.getSpeed()));
				ProgressBar progressbar = new ProgressBar();
				progressbar.setStyle("-fx-accent: #00ff00;");
				progressbar.setProgress(1);
				progressbar.setPrefSize(100.00, 10.00);
				label.setTextFill(Color.WHITE);
				label.setFont(new Font("Arial",15));
				if(i==0){
					progressbar.setLayoutX(1763.00);
					progressbar.setLayoutY(84.00);
					label.setLayoutX(1772.07);
					label.setLayoutX(415.63);
				}else if(i==1){
					progressbar.setLayoutX(1763.00);
					progressbar.setLayoutY(84.00+215.00);
					label.setLayoutX(1772.07);
					label.setLayoutY(415.63+215.00);
				}else{
					progressbar.setLayoutX(1763.00);
					progressbar.setLayoutY(84.00+492.00);
					label.setLayoutX(1772.07);
					label.setLayoutY(415.63+492.00);
				}
				myAnchorPane.getChildren().add(progressbar);
				myAnchorPane.getChildren().add(label);
				pqlabels.add(label);
				pqprogressbars.add(progressbar);
				
			}
		}
	}
	
	public void updateLabels(){
		originallane = battle.getOriginalLanes();
		Lane thislane;
		myScore.setText("Score: "+Integer.toString(battle.getScore()));
		myResources.setText(Integer.toString(battle.getResourcesGathered()));
		myPhase.setText("Phase: "+battle.getBattlePhase().name());
		myTurn.setText("Turn: "+Integer.toString(battle.getNumberOfTurns()));
		myLanes.setText("Lane: "+Integer.toString(battle.getLanes().size()));
		finalscore=battle.getScore();
		for(int i=0;i<3;i++){
			thislane = originallane.get(i);
			if (i==0){
				WallHP_1.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_1.setText(Integer.toString(thislane.getDangerLevel()));
			}else if (i==1){
				WallHP_2.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_2.setText(Integer.toString(thislane.getDangerLevel()));
			}else if (i==2){
				WallHP_3.setProgress((double)thislane.getLaneWall().getCurrentHealth()*1/10000);
				dangerLevel_3.setText(Integer.toString(thislane.getDangerLevel()));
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
