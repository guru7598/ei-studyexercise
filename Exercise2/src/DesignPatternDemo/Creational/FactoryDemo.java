package DesignPatternDemo.Creational;

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() { System.out.println("Drawing Circle"); }
}

class Rectangle implements Shape {
    public void draw() { System.out.println("Drawing Rectangle"); }
}

class ShapeFactory {
    public Shape createShape(String type) {
        if ("Circle".equalsIgnoreCase(type)) return new Circle();
        if ("Rectangle".equalsIgnoreCase(type)) return new Rectangle();
        throw new IllegalArgumentException("Unknown shape: " + type);
    }
}

public class FactoryDemo {
    public static void main(String[] args) {
        ShapeFactory factory = new ShapeFactory();
        Shape shape1 = factory.createShape("Circle");
        Shape shape2 = factory.createShape("Rectangle");

        shape1.draw();
        shape2.draw();
    }
}
