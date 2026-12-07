
package com.vol2.objectorientedsaga;

// Abstract parent class
abstract class shape {

    abstract void area();
}

// Circle class
class CircleShape extends shape {

    double radius = 5;

    @Override
    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + result);
    }
}

// Rectangle class
class RectangleShape extends shape {

    double length = 10;
    double breadth = 5;

    @Override
    void area() {
        double result = length * breadth;
        System.out.println("Area of Rectangle: " + result);
    }
}

// Triangle class
class TriangleShape extends shape {

    double base = 10;
    double height = 5;

    @Override
    void area() {
        double result = 0.5 * base * height;
        System.out.println("Area of Triangle: " + result);
    }
}

// Main class
public class ShapeHierarchy {

    public static void main(String[] args) {

       shape s;

        s = new CircleShape();
        s.area();

        s = new RectangleShape();
        s.area();

        s = new TriangleShape();
        s.area();
    }
}
