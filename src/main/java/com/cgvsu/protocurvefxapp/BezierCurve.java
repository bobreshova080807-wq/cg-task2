package com.cgvsu.protocurvefxapp;

import javafx.geometry.Point2D;
import java.util.ArrayList;

public class BezierCurve {

    //алгоритм де Кастельжо:
    private static Point2D deCasteljau (ArrayList<Point2D> points, double t){

        // есть опорные точки points, между ними строятся отрезки
        // для каждого t 2 новые точки соединяются, и t идет по каждой новой кривой
        // конкретно здесь происходит рекурсия: берут входные точки и на выходе получается одна

        if (points == null || points.isEmpty()){return null;}

        if (points.size() == 1){return points.get(0);}

        ArrayList<Point2D> result = new ArrayList<Point2D>();

        for (int i = 0; i <= points.size() - 2; i++){
            double x1 = points.get(i).getX();
            double y1 = points.get(i).getY();

            double x2 = points.get(i + 1).getX();
            double y2 = points.get(i + 1).getY();

            double newX = x1 * (1 - t) + x2 * t;
            double newY = y1 * (1 - t) + y2 * t;

            Point2D newPoint = new Point2D(newX, newY);

            result.add(newPoint);
        }

        return BezierCurve.deCasteljau(result, t);
    }


    // сэмплирование: задаем шажок для t
    public static ArrayList<Point2D> sample(ArrayList<Point2D> points, double countPoint){

        ArrayList<Point2D> result = new ArrayList<Point2D>();

        for (int i = 0; i <= countPoint - 1; i++){
            double t = (double) i / (countPoint - 1);
            Point2D newPoint = deCasteljau(points, t);
            result.add(newPoint);
        }

        return result;
    }

}
