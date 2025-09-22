package test;

import point.Point;

public class PointTest {
    public static void main(String[] args) {
        Point point  = new Point();
        System.out.println(point);

        point.setX(10);
        point.setY(10);
        System.out.println(point);
    }
}
