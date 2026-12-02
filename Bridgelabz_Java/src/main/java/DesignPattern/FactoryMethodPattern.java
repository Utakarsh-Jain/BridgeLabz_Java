
/*
Pattern 2: Factory Pattern
Purpose: Create objects through a factory.
*/

public class FactoryMethodPattern {

    interface Shape {
        void draw();
    }

    static class Circle implements Shape {
        public void draw() {
            System.out.println("Drawing Circle");
        }
    }

    static class Rectangle implements Shape {
        public void draw() {
            System.out.println("Drawing Rectangle");
        }
    }

    static class ShapeFactory {
        public static Shape getShape(String type) {
            if (type.equalsIgnoreCase("circle")) {
                return new Circle();
            } else if (type.equalsIgnoreCase("rectangle")) {
                return new Rectangle();
            }

            throw new IllegalArgumentException("Invalid shape type");
        }
    }

    public static void main(String[] args) {
        Shape shape1 = ShapeFactory.getShape("circle");
        Shape shape2 = ShapeFactory.getShape("rectangle");

        shape1.draw();
        shape2.draw();
    }
}
