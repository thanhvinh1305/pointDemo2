package test;

import point.MovablePoint;

public class MovablePointTest {
    public static void main(String[] args) {
        MovablePoint movablePoint = new MovablePoint();
        System.out.println(movablePoint);

        movablePoint = new MovablePoint(10,15);
        System.out.println(movablePoint);
        movablePoint.setSpeed(5,5);

        movablePoint.move();
        System.out.println("Chạy lần 1" + movablePoint);

        movablePoint.move().move();
        System.out.println("Chạy lần 2" +  movablePoint);

    }
}
