package com.example.demo3;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.geometry.Pos;
public class Grapes extends Application
{
    protected ComboBox<String> cmbo = new ComboBox<>();

    @Override
    public void start(Stage primaryStage)
    {

        cmbo.getItems().addAll("TOP", "BOTTOM", "LEFT", "RIGHT");
        cmbo.setStyle("-fx-color: green");
        cmbo.setValue("LEFT");


        TextField tfGrape = new TextField("0");
        tfGrape.setPrefColumnCount(3);


        HBox pane_for_settings = new HBox(10);
        pane_for_settings.setAlignment(Pos.CENTER);
        pane_for_settings.getChildren().addAll(new Label("contentDisplay:"),
                cmbo, new Label("graphicTextGap:"), tfGrape);


        ImageView image = new ImageView(new Image("file:/Users/mayankpatel/eclipse-workspace/demo3/src/main/resources/grapes-purple.gif"));


        Label lblGrape = new Label("Grapes", image);
        lblGrape.setGraphicTextGap(0);


        StackPane paneForImage = new StackPane(lblGrape);


        cmbo.setOnAction(e ->
        {
            lblGrape.setContentDisplay(setDisplay());
        });

        tfGrape.setOnAction(e ->
        {
            lblGrape.setGraphicTextGap(Integer.parseInt(tfGrape.getText()));
        });


        BorderPane bpane = new BorderPane();
        bpane.setTop(pane_for_settings);
        bpane.setCenter(paneForImage);


        Scene scene = new Scene(bpane, 500, 300);
        primaryStage.setTitle("GRAPE-PURPLE");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private ContentDisplay setDisplay()
    {
        if (cmbo.getValue().equals("TOP"))
            return ContentDisplay.TOP;
        else if (cmbo.getValue().equals("BOTTOM"))
            return ContentDisplay.BOTTOM;
        else if (cmbo.getValue().equals("LEFT"))
            return ContentDisplay.LEFT;
        else
            return ContentDisplay.RIGHT;
    }
}
