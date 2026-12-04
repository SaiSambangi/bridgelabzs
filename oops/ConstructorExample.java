package oops;


 class Employee{
	 int id;
 String name;
	 Employee(int id, String  name){
		 this.id=id;
		 this.name=name;
		 
	 }
	 
	void display() {
		System.out.println(id+" "+name);
	}
	
	
	public   String displayReturn() {
		return id+" "+name;
	}
	
}





public class ConstructorExample {
public static void main(String[]args) {
	
Employee obj=new Employee(101,"ragu");
obj.display();
System.out.println( obj.displayReturn());
	
}
}
