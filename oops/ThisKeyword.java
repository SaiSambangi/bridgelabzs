package oops;

class Person{
	int age;
	String name;
	
	Person(int age, String name){
		this.age=age;
		this.name=name;
		
	}
	 public void display() {
		System.out.println("age "+age);
		System.out.println("name "+name);
	}
	
}
public class ThisKeyword {
public static void main(String[]args) {
	Person obj=new Person(20, "vijay");
	
	obj.display();
}
}
