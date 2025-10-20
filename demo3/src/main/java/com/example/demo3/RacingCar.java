package com.example.demo3;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polyline;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
public class RacingCar extends Application
{
    public void start(Stage primaryStage) throws Exception
    {

        CarPane car_pane = new CarPane(600, 200);

        Timeline time_line = new Timeline(
                new KeyFrame(Duration.millis(10), e-> car_pane.moveCar(1)));
        time_line.setCycleCount(car_pane.getOneCycleDuration());
        time_line.play();
        time_line.setOnFinished(e->
        {
            car_pane.reset();
            time_line.play();
        });

        Button pause = new Button("Pause");
        pause.setOnAction(e-> time_line.pause());

        Button resume = new Button("Resume");
        resume.setOnAction(e-> time_line.play());

        Button increase = new Button("Increase");
        increase.setOnAction(e->
        {
            time_line.setRate(time_line.getCurrentRate() + 1);
        });

        Button decrease = new Button("Decrease");
        decrease.setOnAction(e->
        {
            if (time_line.getCurrentRate() <= 0) return;

            time_line.setRate(time_line.getCurrentRate() - 1);
        });

        HBox hButton = new HBox(pause,resume,increase,decrease);
        hButton.setSpacing(10);
        hButton.setAlignment(Pos.CENTER);
        hButton.setPadding(new Insets(5, 5, 5, 5));


        BorderPane border_pane = new BorderPane(car_pane, null, null, hButton, null);
        border_pane.setOnKeyPressed(e->
        {
            switch (e.getCode())
            {
                case UP: increase.fire(); break;
                case DOWN: decrease.fire(); break;
            }
        });
        primaryStage.setScene(new Scene(border_pane));
        primaryStage.setTitle("RacingCar");
        primaryStage.show();

    }

    public static void main(String[] args)
    {
        Application.launch(args);

    }

    private class CarPane extends Pane
    {

        private double w;
        private double h;


        private double left_tireX;
        private double leftTireY;
        private double tireRadius;

        Circle[] tire = new Circle[2];
        Polyline cover = new Polyline();
        ObservableList<Double> point;
        Rectangle base;

        private CarPane(double width, double height)
        {

            w = width;
            h = height;
            left_tireX = w * 0.2;
            leftTireY = h * 0.9;
            tireRadius = h * 0.1;

            setMinWidth(w);
            setMinHeight(h);

            setMaxWidth(w);
            setMaxHeight(h);

            reset();
        }

        public void reset()
        {

            if (point != null)
                point.clear();
            getChildren().clear();
            drawCar();
            moveCar(tireRadius * 13 * -1);
        }

        public void drawCar()
        {
            for (int j = 0; j < tire.length; j++)
            {
                tire[j] = new Circle(left_tireX + (j * 4 * tireRadius), leftTireY, tireRadius);
                tire[j].setStroke(Color.BLACK);
                tire[j].setFill(Color.TRANSPARENT);

            }

            double baseX = tire[0].getCenterX() - tire[0].getRadius() * 3;
            double baseY = tire[0].getCenterY() - tire[0].getRadius() * 3;
            base = new Rectangle(baseX, baseY, tireRadius * 10, tireRadius * 2);
            base.setFill(Color.TRANSPARENT);
            base.setStroke(Color.BLACK);

            double startX = base.getX() + tireRadius * 2;
            double startY = base.getY();
            double currentX = startX;
            double currentY = startY;

            point = cover.getPoints();

            double distance = tireRadius * 2;
            point.addAll(currentX, currentY);

            currentX += distance;
            currentY -= distance;
            point.addAll(currentX, currentY);

            currentX += distance;
            point.addAll(currentX,currentY);

            currentX += distance;
            currentY += distance;
            point.addAll(currentX,currentY);

            point.addAll(startX, startY);
            cover.setFill(Color.BLUE);

            getChildren().addAll(tire);
            getChildren().add(base);
            getChildren().add(cover);
        }

        private void moveCar(double distance)
        {

            for (Circle cr : tire) {
                cr.setCenterX(cr.getCenterX() + distance);
            }

            base.setX(base.getX() + distance);

            for (int j = 0; j < point.size(); j += 2)
            {
                point.set(j, point.get(j) + distance);
            }

        }

        public int getOneCycleDuration()
        {
            return (int)w;
        }
    }
}
