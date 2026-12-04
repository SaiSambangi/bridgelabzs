
package design;

import java.util.Scanner;

public class DecoratorPattern {

    interface Coffee {
        String getDescription();
        int getCost();
    }

    static class BasicCoffee implements Coffee {

        public String getDescription() {
            return "Basic Coffee";
        }

        public int getCost() {
            return 50;
        }
    }

    static class MilkDecorator implements Coffee {

        Coffee coffee;

        MilkDecorator(Coffee coffee) {
            this.coffee = coffee;
        }

        public String getDescription() {
            return coffee.getDescription() + " + Milk";
        }

        public int getCost() {
            return coffee.getCost() + 20;
        }
    }

    static class ChocolateDecorator implements Coffee {

        Coffee coffee;

        ChocolateDecorator(Coffee coffee) {
            this.coffee = coffee;
        }

        public String getDescription() {
            return coffee.getDescription() + " + Chocolate";
        }

        public int getCost() {
            return coffee.getCost() + 30;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Coffee coffee = new BasicCoffee();

        System.out.println("1. Add Milk (20)");
        System.out.println("2. Add Chocolate (30)");
        System.out.println("3. Add Both");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            coffee = new MilkDecorator(coffee);
        } else if (choice == 2) {
            coffee = new ChocolateDecorator(coffee);
        } else if (choice == 3) {
            coffee = new MilkDecorator(coffee);
            coffee = new ChocolateDecorator(coffee);
        } else {
            System.out.println("Invalid choice");
            sc.close();
            return;
        }

        System.out.println("Coffee: " + coffee.getDescription());
        System.out.println("Total Cost: " + coffee.getCost());

        sc.close();
    }
}
