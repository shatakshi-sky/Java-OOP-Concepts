import java.util.Scanner;

// Creating an interface
interface Shape {
    void calculateArea();
}

// Circle class implementing Shape interface
class Circle implements Shape {

    double radius;

    Circle(double r) {
        radius = r;
    }

    public void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

// Rectangle class implementing Shape interface
class Rectangle implements Shape {

    double length, breadth;

    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }

    public void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

// Triangle class implementing Shape interface
class Triangle implements Shape {

    double base, height;

    Triangle(double b, double h) {
        base = b;
        height = h;
    }

    public void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Area of Triangle: " + area);
    }
}

// Main class
public class ShapeArea {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of Circle: ");
        double r = sc.nextDouble();

        System.out.print("Enter length of Rectangle: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth of Rectangle: ");
        double b = sc.nextDouble();

        System.out.print("Enter base of Triangle: ");
        double base = sc.nextDouble();

        System.out.print("Enter height of Triangle: ");
        double h = sc.nextDouble();

        Shape s1 = new Circle(r);
        Shape s2 = new Rectangle(l, b);
        Shape s3 = new Triangle(base, h);

        System.out.println("\n----- Area Calculation -----");

        s1.calculateArea();
        s2.calculateArea();
        s3.calculateArea();

        sc.close();
    }
}
