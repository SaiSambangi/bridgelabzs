package oops;

class Student{
	int id;
	String name;
	
	public void display() {
		System.out.println(id);
		System.out.println(name);
		
	}
	public  String toString() {
		return id+"  "+name;
	}
}

public class ClassAndObject {
public static void main(String[]args) {
	Student obj=new Student();
	obj.id=101;
	obj.name="sai";
	obj.display();
	System.out.println(obj.toString());
	
}
}
