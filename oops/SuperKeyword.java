package oops;


class Parent{
	int number=100;
	
}
class Child extends Parent{
	int number =200;
	


public void display() {
	System.out.println(number);
	System.out.println(super.number);
}
}
public class SuperKeyword {
public static void main(String[]args) {
	Child obj=new Child();
	obj.display();
}
}
