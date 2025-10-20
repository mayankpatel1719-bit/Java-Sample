package com.example.demo3;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.text.Text;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.GridPane;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
public class SliderAndScrollBar extends Application
{
    protected Text txt = new Text("RED-GREEN-BLUE");
    protected Slider redSlider = new Slider();
    protected Slider greenSlider = new Slider();
    protected Slider blueSlider = new Slider();
    protected Slider totalOpacity = new Slider();

    @Override
    public void start(Stage primaryStage)
    {

        StackPane paneForText = new StackPane(txt);
        paneForText.setPadding(new Insets(20, 10, 5, 10));


        redSlider.setMin(0.0);
        redSlider.setMax(1.0);
        greenSlider.setMin(0.0);
        greenSlider.setMax(1.0);
        blueSlider.setMin(0.0);
        blueSlider.setMax(1.0);
        totalOpacity.setMin(0.0);
        totalOpacity.setMax(1.0);


        redSlider.valueProperty().addListener(ov -> setColor());
        greenSlider.valueProperty().addListener(ov -> setColor());
        blueSlider.valueProperty().addListener(ov -> setColor());
        totalOpacity.valueProperty().addListener(ov -> setColor());
        totalOpacity.setValue(1);


        GridPane pane_for_sliders = new GridPane();
        pane_for_sliders.setAlignment(Pos.CENTER);
        pane_for_sliders.setVgap(5);
        pane_for_sliders.setHgap(5);
        pane_for_sliders.add(new Label("Red"), 0, 0);
        pane_for_sliders.add(redSlider, 1, 0);
        pane_for_sliders.add(new Label("Green"), 0, 1);
        pane_for_sliders.add(greenSlider, 1, 1);
        pane_for_sliders.add(new Label("Blue"), 0, 2);
        pane_for_sliders.add(blueSlider, 1, 2);
        pane_for_sliders.add(new Label("Opacity"), 0, 3);
        pane_for_sliders.add(totalOpacity, 1, 3);


        BorderPane pane = new BorderPane();
        pane.setTop(paneForText);
        pane.setCenter(pane_for_sliders);


        Scene scene = new Scene(pane, 250, 150);
        primaryStage.setTitle("SliderAndScrollBar");
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void setColor()
    {
        txt.setFill(new Color(redSlider.getValue(), greenSlider.getValue(),
                blueSlider.getValue(), totalOpacity.getValue()));
    }
}
