package com.cgvsu.protocurvefxapp;

import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class ProtoCurveController {

    @FXML
    AnchorPane anchorPane;
    @FXML
    private Canvas canvas;

    ArrayList<Point2D> points = new ArrayList<Point2D>();

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> canvas.setWidth(newValue.doubleValue()));
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> canvas.setHeight(newValue.doubleValue()));

        canvas.setOnMouseClicked(event -> {
            switch (event.getButton()) {
                case PRIMARY -> handlePrimaryClick(canvas.getGraphicsContext2D(), event);
            }
        });
    }

    private void handlePrimaryClick(GraphicsContext graphicsContext2D, MouseEvent event) {

        points.add(new Point2D(event.getX(), event.getY()));
        redraw();

    }


    private void redraw(){

        canvas.getGraphicsContext2D().clearRect(0, 0, canvas.getWidth(), canvas.getHeight()); // очистка экрана, чтобы линии не накладывались

        canvas.getGraphicsContext2D().setLineDashes(10, 5); // теперь пунктир
        for (int i = 0; i <= points.size() - 2; i++){
            canvas.getGraphicsContext2D().strokeLine(points.get(i).getX(), points.get(i).getY(),
                    points.get(i + 1).getX(), points.get(i + 1).getY()); //соединяем соседние точки пунктиром
        }
        canvas.getGraphicsContext2D().setLineDashes(); // сброс пунктира

        canvas.getGraphicsContext2D().setStroke(Color.RED);

        ArrayList<Point2D> result = BezierCurve.sample(points, 500);
        for (int i = 0; i <= result.size() - 2; i++){
            canvas.getGraphicsContext2D().strokeLine(result.get(i).getX(), result.get(i).getY(),
                    result.get(i + 1).getX(), result.get(i + 1).getY());
        }

        canvas.getGraphicsContext2D().setStroke(Color.BLACK);


        final int POINT_RADIUS = 3;

        for (int i = 0; i <= points.size() - 1; i++){
            canvas.getGraphicsContext2D().fillOval(points.get(i).getX() - POINT_RADIUS,
                    points.get(i).getY() - POINT_RADIUS, 2 * POINT_RADIUS, 2 * POINT_RADIUS); // поставили точки
        }

    }

}