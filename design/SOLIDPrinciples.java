
package design;

public class SOLIDPrinciples {

    // SRP: Single Responsibility Principle
    static class Printer {
        void print(String message) {
            System.out.println("Printing: " + message);
        }
    }

    // OCP: Open/Closed Principle
    interface Discount {
        double calculate(double price);
    }

    static class FestivalDiscount implements Discount {
        public double calculate(double price) {
            return price * 0.10;
        }
    }

    // LSP: Liskov Substitution Principle
    static class Bird {
        void eat() {
            System.out.println("Bird is eating");
        }
    }

    static class Sparrow extends Bird {
        void fly() {
            System.out.println("Sparrow is flying");
        }
    }

    // ISP: Interface Segregation Principle
    interface Workable {
        void work();
    }

    static class Employee implements Workable {
        public void work() {
            System.out.println("Employee is working");
        }
    }

    // DIP: Dependency Inversion Principle
    interface Message {
        void send();
    }

    static class Email implements Message {
        public void send() {
            System.out.println("Email sent");
        }
    }

    static class Notification {
        Message message;

        Notification(Message message) {
            this.message = message;
        }

        void notifyUser() {
            message.send();
        }
    }

    public static void main(String[] args) {

        Printer printer = new Printer();
        printer.print("Hello Java");

        Discount discount = new FestivalDiscount();
        System.out.println("Discount: " +
                discount.calculate(1000));

        Sparrow sparrow = new Sparrow();
        sparrow.eat();
        sparrow.fly();

        Employee employee = new Employee();
        employee.work();

        Message email = new Email();
        Notification notification = new Notification(email);
        notification.notifyUser();
    }
}
