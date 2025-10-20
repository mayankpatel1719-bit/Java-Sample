package com.example.test2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;




public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {

        GridPane gdpane = new GridPane();

        // Place nodes in the pane

        gdpane.add(new ImageView(new Image("file:/Users/mayankpatel/IdeaProjects/uk.gif")), 0, 0);

        gdpane.add(new ImageView(new Image("file;/Users/mayankpatel/IdeaProjects/ca.gif")), 1, 0);

        gdpane.add(new ImageView(new Image("file:/Users/mayankpatel/IdeaProjects/china.gif")), 0, 1);

        gdpane.add(new ImageView(new Image("file:/Users/mayankpatel/IdeaProjects/us.gif")), 1, 1);

        // Create a scene and place it in the stage

        Scene scene = new Scene(gdpane);

        stage.setTitle("CountryFlags"); // Set the stage title

        stage.setScene(scene); // Place the scene in the stage

        stage.show();
    }

    public static void main(String[] args) {

        launch();
    }
}