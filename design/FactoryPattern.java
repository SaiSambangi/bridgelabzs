
package design;

import java.util.Scanner;

public class FactoryPattern {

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

        Shape getShape(String type) {

            if (type.equalsIgnoreCase("circle")) {
                return new Circle();
            } else if (type.equalsIgnoreCase("rectangle")) {
                return new Rectangle();
            }

            return null;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Circle");
        System.out.println("2. Rectangle");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        ShapeFactory factory = new ShapeFactory();

        Shape shape = null;

        if (choice == 1) {
            shape = factory.getShape("circle");
        } else if (choice == 2) {
            shape = factory.getShape("rectangle");
        }

        if (shape != null) {
            shape.draw();
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
