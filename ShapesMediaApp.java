import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class ShapesMediaApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create a pane to hold the shapes
        Pane pane = new Pane();

        Rectangle rectangle = new Rectangle(50, 50, 80, 70);
        rectangle.setFill(Color.ORANGERED);
        pane.getChildren().add(rectangle);

        Circle circle = new Circle(200, 100, 50);
        circle.setFill(Color.DARKGOLDENROD);
        pane.getChildren().add(circle);

        Line line = new Line(50, 200, 300, 200);
        line.setStroke(Color.DODGERBLUE);
        line.setStrokeWidth(20);
        pane.getChildren().add(line);
        
        Scene scene = new Scene(pane, 400, 500);
        primaryStage.setTitle("Shapes :D");
        primaryStage.setScene(scene);
        primaryStage.show();
        String url = "https://dn801702.us.archive.org/0/items/soundcloud-222379095/222379095.mp3";

        Media media = new Media(url);

        MediaPlayer player = new MediaPlayer(media);

        Button playButton = new Button("Play");
        playButton.setLayoutX(150);
        playButton.setLayoutY(400);
        pane.getChildren().add(playButton);

        playButton.setOnAction(e -> player.play());

        Button stopButton = new Button("Stop");
        stopButton.setLayoutX(250);
        stopButton.setLayoutY(400);
        pane.getChildren().add(stopButton);

        stopButton.setOnAction(e -> player.stop());
    }
    public static void main(String[] args) {
        launch(args);
    }
    
}
