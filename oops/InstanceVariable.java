package oops;



class Car {
    String brand;
    int price;
}

public class InstanceVariable {
    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car();

        c1.brand = "BMW";
        c1.price = 5000000;

        c2.brand = "Audi";
        c2.price = 4000000;

        System.out.println(c1.brand + " " + c1.price);
        System.out.println(c2.brand + " " + c2.price);
    
    	
    }
}

