package org.example;

public class Point {
    private int x;
    private int y;

    public double distance() {
        return Math.sqrt(((this.x - 0) * (this.x - 0)) + ((this.y - 0) * (this.y - 0)));
    }

    public double distance(Point parameter) {
        if (parameter == null) {
            return 0;
        }
        return Math.sqrt(((this.x - parameter.x) * (this.x - parameter.x)) + ((this.y - parameter.y) * (this.y - parameter.y)));
    }

    public double distance(int a, int b) {
        return Math.sqrt(((this.x - a) * (this.x - a)) + ((this.y - b) * (this.y - b)));
    }

    public Point() {
    }

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

}
