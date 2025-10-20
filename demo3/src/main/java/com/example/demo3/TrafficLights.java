package com.example.demo3;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Shape;
import javafx.stage.Stage;
public class TrafficLights extends Application
{
    @Override
    public void start(Stage primaryStage) throws Exception
    {

        Pane pn = new TrafficLightPane(400, 400);

        primaryStage.setScene(new Scene(pn));
        primaryStage.setTitle("RED-YELLOW-GREEN LIGHTS");
        primaryStage.show();
    }

    private class TrafficLightPane extends Pane
    {

        double wd;
        double ht;
        private TrafficLightPane(double width, double height)
        {

            wd = width;
            ht = height;
            setPrefWidth(wd);
            setPrefHeight(ht);

            Rectangle rectangle = new Rectangle(wd / 3, ht / 6, wd /3, ht / 1.5);
            rectangle.setFill(Color.TRANSPARENT);
            rectangle.setStroke(Color.BLACK);
            getChildren().add(rectangle);

            String[] color_string = {
                    "Red", "Yellow", "Green"
            };

            ToggleGroup t_group = new ToggleGroup();

            Circle[] circle = new Circle[3];
            Color[] color = new Color[]{Color.RED, Color.YELLOW, Color.GREEN};
            double[] circle_y = new double[]{0.3, 0.5, 0.7};
            RadioButton[] rygColor = new RadioButton[circle.length];

            for (int j = 0; j < circle.length; j++)
            {
                circle[j] = new Circle(wd / 2, ht * circle_y[j], wd * 0.09);
                circle[j].setFill(Color.TRANSPARENT);
                circle[j].setStroke(Color.BLACK);
                rygColor[j] = new RadioButton(color_string[j]);

                final int index = j;
                rygColor[j].setOnAction(e->
                {
                    resetColors(circle);
                    circle[index].setFill(color[index]);
                });
                rygColor[j].setToggleGroup(t_group);
            }
            HBox radio_button_pane = new HBox(10);
            radio_button_pane.getChildren().addAll(rygColor);
            radio_button_pane.setAlignment(Pos.CENTER);
            radio_button_pane.setLayoutX(wd * 0.2);
            radio_button_pane.setLayoutY(ht - 30);

            getChildren().addAll(circle);
            getChildren().addAll(radio_button_pane);
        }
        private void resetColors(Shape[] shape)
        {
            for (Shape sp : shape)
            {
                sp.setFill(Color.TRANSPARENT);
            }
        }
    }
}
