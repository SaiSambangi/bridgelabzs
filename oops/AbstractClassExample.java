
package oops;

abstract class Employee1 {
    abstract void calculateSalary();

    void company() {
        System.out.println("Working at ABC Company");
    }
}

class Developer extends Employee1 {
    @Override
    void calculateSalary() {
        System.out.println("Salary: 40000");
    }
}

public class AbstractClassExample {
    public static void main(String[] args) {
        Developer d = new Developer();

        d.company();
        d.calculateSalary();
    }
}
