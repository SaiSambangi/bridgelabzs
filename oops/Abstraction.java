
package oops;

abstract class Vehicl {
    abstract void start();

    void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Bike extends Vehicl {
    @Override
    void start() {
        System.out.println("Bike started");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Vehicl v = new Bike();

        v.start();
        v.stop();
    }
}
