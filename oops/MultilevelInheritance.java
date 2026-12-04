
package oops;

class Grandfather {
    void house() {
        System.out.println("Grandfather's house");
    }
}

class Father1 extends Grandfather {
    void car() {
        System.out.println("Father's car");
    }
}

class Son1 extends Father1 {
    void bike() {
        System.out.println("Son's bike");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Son1 s = new Son1();

        s.house();
        s.car();
        s.bike();
    }
}
