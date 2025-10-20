package com.example.demo3;
import javafx.application.Application;
import javafx.scene.input.MouseButton;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.Node;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
public class Dots extends Application
{
    @Override
    public void start(Stage primaryStage)
    {
        Pane pane = new Pane();
        
        pane.setOnMouseClicked(e ->
        {
            Circle dot = new Circle(e.getX(), e.getY(), 5);
            dot.setFill(Color.WHITE);
            dot.setStroke(Color.RED);
            if (e.getButton() == MouseButton.PRIMARY)
            {
                pane.getChildren().add(dot);
            }
            else if (e.getButton() == MouseButton.SECONDARY)
            {
                ObservableList<Node> lt = pane.getChildren();
                for (int j = 0; j < lt.size(); j++)
                {
                    Circle cr = (Circle)lt.get(j);
                    if (dot.contains(cr.getCenterX(), cr.getCenterY()))
                    {
                        lt.remove(j);
                    }
                }
            }
        });
        Scene scene = new Scene(pane);
        primaryStage.setTitle("Dots");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
