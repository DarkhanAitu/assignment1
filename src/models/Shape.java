package models;

import java.util.ArrayList;
import java.util.List;

public class Shape {

    private List<Point> points;

    public Shape() {
        points = new ArrayList<>();
    }

    public void addPoint(Point point) {
        if (point != null) {
            points.add(point);
        }
    }

    private double sideLength(int index) {
        Point current = points.get(index);
        Point next = points.get((index + 1) % points.size());
        return current.distanceTo(next);
    }

    public double getPerimeter() {
        if (points.size() < 3) return 0;

        double sum = 0;
        for (int i = 0; i < points.size(); i++) {
            sum += sideLength(i);
        }
        return sum;
    }

    public double findMaxSide() {
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            double length = sideLength(i);
            if (length > max) {
                max = length;
            }
        }
        return max;
    }

    public double calculateAverageSide() {
        if (points.isEmpty()) return 0;
        return getPerimeter() / points.size();
    }

    public void printAllPoints() {
        for (Point p : points) {
            System.out.println(p);
        }
    }
}
