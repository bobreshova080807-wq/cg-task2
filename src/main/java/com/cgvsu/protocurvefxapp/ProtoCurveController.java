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

    private int draggedPointIndex = -1;

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> canvas.setWidth(newValue.doubleValue()));
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> canvas.setHeight(newValue.doubleValue()));

        canvas.setOnMousePressed(event -> { // рисование точки, если точка не попала в области перетаскивания
            double x = event.getX();
            double y = event.getY();
            int index = findNearestPointIndex(x, y, 10);

            if (index != -1){
                draggedPointIndex = index;
            }
            else {
                points.add(new Point2D(event.getX(), event.getY()));
                redraw();
            }
        });

        canvas.setOnMouseDragged(event -> { //обновление координаты точки / перерисовка
            if (draggedPointIndex != -1){
                points.set(draggedPointIndex, new Point2D(event.getX(), event.getY()));
                redraw();
            }
        });

        canvas.setOnMouseReleased(event -> { // сброс индекса
            draggedPointIndex = -1;
        });

    }

    private int findNearestPointIndex(double mouseX, double mouseY, double lim){ // возвращает индекс точки

        double rMin = Double.MAX_VALUE;
        int index = -1;

        for (int i = 0; i <= points.size() - 1; i++){
            Point2D point2D = points.get(i);

            double dx = mouseX - point2D.getX();
            double dy = mouseY - point2D.getY();
            double r = Math.sqrt((Math.pow(dx, 2) + Math.pow(dy, 2)));

            if (r < rMin){
                rMin = r;
                index = i;
            }
        }

        if (rMin < lim) {return index;}
        else {return -1;}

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