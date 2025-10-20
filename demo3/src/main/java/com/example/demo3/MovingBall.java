package com.example.demo3;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
public class MovingBall extends Application
{
    @Override
    public void start(Stage primaryStage) throws Exception
    {

        double width = 400;
        double height = 400;
        BallPane ball_pane = new BallPane(width / 2,height / 2, Math.min(width,height) / 15);

        Button bt_up = new Button("Up");
        bt_up.setOnAction(e -> ball_pane.moveUp());

        Button bt_down = new Button("Down");
        bt_down.setOnAction(e -> ball_pane.moveDown());

        Button bt_left = new Button("Left");
        bt_left.setOnAction(e -> ball_pane.moveLeft());

        Button bt_right = new Button("Right");
        bt_right.setOnAction(e -> ball_pane.moveRight());

        HBox button = new HBox(bt_up, bt_down, bt_left, bt_right);
        button.setAlignment(Pos.BOTTOM_CENTER);
        button.setSpacing(10);
        button.setPadding(new Insets(10, 10, 10, 10));

        BorderPane pane = new BorderPane();
        pane.setCenter(ball_pane);
        pane.setBottom(button);

        Scene scene = new Scene(pane, width, height);
        primaryStage.setScene(scene);
        primaryStage.setTitle("MovingBall");
        primaryStage.show();
    }

    private class BallPane extends Pane
    {

        private Circle bCircle;

        public BallPane()
        {
            this(0, 0, 10);
        }
        public BallPane(double centerX, double centerY, double radius)
        {
            bCircle = new Circle(centerX, centerY, radius);
            getChildren().add(bCircle);
        }

        public void moveUp()
        {
            if (bCircle.getCenterY() - bCircle.getRadius()  - 10 < 0) return;
            bCircle.setCenterY(bCircle.getCenterY() - 10);
        }
        public void moveDown()
        {
            if (bCircle.getCenterY() + bCircle.getRadius() + 10 > getHeight()) return;

            bCircle.setCenterY(bCircle.getCenterY() + 10);
        }
        public void moveRight()
        {
            if (bCircle.getCenterX() + bCircle.getRadius() + 10 > getWidth()) return;
            bCircle.setCenterX(bCircle.getCenterX() + 10);
        }
        public void moveLeft()
        {
            if (bCircle.getCenterX() - bCircle.getRadius()  - 10 < 0) return;
            bCircle.setCenterX(bCircle.getCenterX() - 10);

        }

    }

    public static void main(String[] args)
    {
        Application.launch(args);
    }
}
