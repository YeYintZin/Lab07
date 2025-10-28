package lab07;

import java.util.HashSet;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Lab07 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        stage.setTitle("Lab07");
        Pane root = new Pane();
        
        // The shapes!!
        Circle circleA = new Circle(50, 50, 50);
        circleA.setFill(Color.SEAGREEN);
        Line lineB = new Line(0, 0, 0, 100);
        lineB.setScaleX(5);
        lineB.setLayoutX(450);
        lineB.setLayoutY(650);
//        Rectangle linePath = new Rectangle(450, 600, 10, 200);
        Rectangle pathRec = new Rectangle(50, 50, 800, 400);
        // 800/s, N: 1s, P: 1.5s, Q: 2.5s, M: 3s
        pathRec.setStroke(Color.BLACK);
        pathRec.setFill(null);
        root.getChildren().addAll(pathRec, circleA, lineB);
        
        // Section A
        PathTransition pt = new PathTransition(Duration.millis(6000), pathRec, circleA);
        pt.setCycleCount(1);
        pt.setRate(-1);
        //Section B.1
        FadeTransition ft = new FadeTransition(Duration.millis(2000), lineB);
        ft.setFromValue(1);
        ft.setToValue(0);
        ft.setCycleCount(1);
        ft.setOnFinished(e -> {
            lineB.setOpacity(1);
        });
        //Section B.2
        ScaleTransition st = new ScaleTransition(Duration.millis(500), lineB);
        st.setByX(1.5);
        st.setByY(1.5);
        st.setCycleCount(2);
        st.setAutoReverse(true);
        PauseTransition delay1 = new PauseTransition(Duration.millis(2000));
        delay1.setOnFinished(e -> {
            st.play();
        });
        //Section B.3
        RotateTransition rt = new RotateTransition(Duration.millis(2000), lineB);
        rt.setByAngle(360);
        rt.setCycleCount(1);
        PauseTransition delay2 = new PauseTransition(Duration.millis(3000));
        delay2.setOnFinished(e -> {
            rt.play();
        });
        //Section B.4
        TranslateTransition tt = new TranslateTransition(Duration.millis(500), lineB);
        tt.setToX(100);
        rt.setOnFinished(e -> {
            tt.play();
        });
        
        Button play = new Button("Play");
        play.setLayoutX(50);
        play.setLayoutY(800);
        play.setOnAction(e -> {
            pt.play();
            ft.play();
            delay1.play();
            delay2.play();
        });
        root.getChildren().add(play);
        Button exit = new Button("Exit");
        exit.setLayoutX(150);
        exit.setLayoutY(800);
        exit.setOnAction(e -> {
            stage.hide();
        });
        root.getChildren().add(exit);

        Scene scene = new Scene(root, 900, 900);
        stage.setScene(scene);
        stage.show();
    }
    
}
