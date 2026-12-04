
package oops;

class Animal2 {
}

class Dog2 extends Animal2 {
}

public class InstanceOfExample {
    public static void main(String[] args) {
        Animal2 a = new Dog2();

        System.out.println(a instanceof Animal2);
        System.out.println(a instanceof Dog2);
        System.out.println(a instanceof Object);
    }
}
