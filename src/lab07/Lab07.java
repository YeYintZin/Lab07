package lab07;

import java.util.HashSet;
import javafx.animation.Animation;
import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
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
        lineB.setLayoutY(700);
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
        pt.play();
        
        //Section B.1
        FadeTransition ft = new FadeTransition(Duration.millis(2000), lineB);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.setCycleCount(2);
        ft.play();
        //Section B.2
        ScaleTransition st = new ScaleTransition(Duration.millis(1000), lineB);
        st.setByX(1.5);
        st.setByY(1.5);
        st.setCycleCount(Animation.INDEFINITE);
        st.setAutoReverse(true);
        st.play();
        //Section B.3
        RotateTransition rt = new RotateTransition(Duration.millis(2000), lineB);
        rt.setByAngle(360);
        rt.setCycleCount(Animation.INDEFINITE);
        rt.play();
        //Section B.4

        Scene scene = new Scene(root, 900, 900);
        stage.setScene(scene);
        stage.show();
    }
    
}
