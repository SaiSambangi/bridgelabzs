
package oops;

interface Payment {
    void pay();
}

class GooglePay implements Payment {
    @Override
    public void pay() {
        System.out.println("Payment using Google Pay");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Payment p = new GooglePay();

        p.pay();
    }
}
