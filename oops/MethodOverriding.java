
package oops;

class Bank {
    void interest() {
        System.out.println("General bank interest");
    }
}

class SBI extends Bank {
    @Override
    void interest() {
        System.out.println("SBI interest rate");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Bank b = new SBI();
        b.interest();
    }
}
