package game.gui;
	
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;


public class Main extends Application {
	@FXML
	MediaView mymediaview;
	
	@Override
	public void start(Stage primaryStage){
		try {
			Parent root = FXMLLoader.load(getClass().getResource("Start.fxml"));
			/*FXMLLoader loader = new FXMLLoader(getClass().getResource("Start.fxml"));
			root = loader.load();
			Controller_Start controller_start = loader.getController();
			controller_start.start(primaryStage);*/
			/*BorderPane root2 = new BorderPane();
			Image background = new Image("background.jpg");
			ImageView bgview = new ImageView(background);
			bgview.setFitWidth(1920);
			bgview.setFitHeight(1080);
			bgview.setX(0);
			bgview.setY(0);
			root2.getChildren().add(bgview);
			bgview.setFitHeight(1080);*/
			Image icon = new Image ("child.png");
			/*Image easy_btn = new Image("easy.png");
			ImageView easy_button = new ImageView (easy_btn);
			Image hard_btn = new Image("easy.png");
			ImageView hard_button = new ImageView (hard_btn);
			Button easy= new Button();
			easy.setGraphic(easy_button);
			easy_button.fitWidthProperty().bind(easy.widthProperty());
	        easy_button.fitHeightProperty().bind(easy.heightProperty());
			Button hard= new Button("Hard");
			hard.setGraphic(hard_button);
			hard_button.fitWidthProperty().bind(hard.widthProperty());
	        hard_button.fitHeightProperty().bind(hard.heightProperty());
			root2.setBottom(hard);
			root2.setAlignment(easy, Pos.CENTER);
			root2.setBottom(easy);
		    root2.setMargin(easy, new Insets(0,0,100,500));
            easy.setPrefSize(130,80);*/
			Scene scene = new Scene(root,1920,1080);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.getIcons().add(icon);
			primaryStage.setTitle("Attack On Titan - Utopia");
			primaryStage.setScene(scene);
			/*primaryStage.setFullScreenExitHint("If you're a chicken leave using Esc");*/
			primaryStage.setFullScreen(true);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
