
interface Shape {
    double area();
    void draw();
    void rotate();
    void move(int dx, int dy);
    void printDetails(); 
}

class Circle implements Shape {
    private String name;
    private int x, y; // Center coord
    private double radius;

    public Circle(String name, int x, int y, double radius) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle: " + name);
    }

    @Override
    public void rotate() {
        System.out.println(name + " rotated 360 degrees. (It looks the same!)");
    }

    @Override
    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void printDetails() {
        System.out.printf("%s [Center: (%d, %d), Radius: %.2f, Area: %.2f]%n", 
                          name, x, y, radius, area());
    }
}

class Rectangle implements Shape {
    private String name;
    private int x, y; 
    private double width, height;

    public Rectangle(String name, int x, int y, double width, double height) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle: " + name);
    }

    @Override
    public void rotate() {
        double temp = width;
        width = height;
        height = temp;
        System.out.println(name + " rotated 90 degrees.");
    }

    @Override
    public void move(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    @Override
    public void printDetails() {
        System.out.printf("%s [Top-Left: (%d, %d), Width: %.2f, Height: %.2f, Area: %.2f]%n", 
                          name, x, y, width, height, area());
    }
}

public class Ass23 {
    public static void main(String[] args) {
        // Create 2 Circles
        Shape circle1 = new Circle("Circle 1", 0, 0, 5.0);
        Shape circle2 = new Circle("Circle 2", 10, 10, 3.5);

        // Create 3 Rectangles
        Shape rect1 = new Rectangle("Rectangle 1", 0, 0, 4.0, 6.0);
        Shape rect2 = new Rectangle("Rectangle 2", 5, 5, 10.0, 2.0);
        Shape rect3 = new Rectangle("Rectangle 3", -2, -2, 7.0, 7.0);

        
        Shape[] shapes = {circle1, circle2, rect1, rect2, rect3};

        System.out.println("--- BEFORE MOVING ---");
        for (Shape shape : shapes) {
            shape.printDetails();
        }

        // Move all shapes by dx=3 and dy=4
        for (Shape shape : shapes) {
            shape.move(3, 4);
        }

        System.out.println("\n--- AFTER MOVING (dx=+3, dy=+4) ---");
        for (Shape shape : shapes) {
            shape.printDetails();
        }
    }
}