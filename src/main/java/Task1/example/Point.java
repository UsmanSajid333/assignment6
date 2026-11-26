package Task1.example;

public class Point {

    // attributes: the x and y coordinates
    private int x;
    private int y;

    // constructor: sets x and y when we create a point
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // getter for x
    public int getX() {
        return x;
    }

    // setter for x
    public void setX(int x) {
        this.x = x;
    }

    // getter for y
    public int getY() {
        return y;
    }

    // setter for y
    public void setY(int y) {
        this.y = y;
    }

    // returns the distance from (0,0) to this point: sqrt(x*x + y*y)
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }

    // moves the point by dx and dy
    public void translate(int dx, int dy) {
        x = x + dx;
        y = y + dy;
    }

    // returns the point as text in the format [x;y]
    public String toString() {
        return "[" + x + ";" + y + "]";
    }

    // returns the distance between this point and another point p
    public double distance(Point p) {
        int dx = p.getX() - x;
        int dy = p.getY() - y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // changes both coordinates at once
    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // main method: tests the class
    public static void main(String[] args) {
        Point a = new Point(3, 4);
        System.out.println("Point a: " + a);
        System.out.println("Distance from origin: " + a.distanceFromOrigin());

        Point b = new Point(5, 3);
        b.translate(2, 1);
        System.out.println("b after translate(2,1): " + b);

        System.out.println("Distance between a and b: " + a.distance(b));

        b.setLocation(10, 20);
        System.out.println("b after setLocation(10,20): " + b);

        System.out.println("a.getX() = " + a.getX() + ", a.getY() = " + a.getY());
    }
}