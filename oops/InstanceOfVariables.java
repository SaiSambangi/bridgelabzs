
package oops;



class Vehicle {
    String brand;
    int price;
}
public class InstanceOfVariables {
    public static void main(String[] args) {
        Vehicle c1 = new Vehicle();
        Vehicle c2 = new Vehicle();

        c1.brand = "BMW";
        c1.price = 5000000;

        c2.brand = "Audi";
        c2.price = 4000000;

       System.out.println(c1.brand + " " + c1.price);
       System.out.println(c2.brand + " " + c2.price);
    }
}





