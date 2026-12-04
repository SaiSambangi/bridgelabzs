package oops;


class AccessDemo{
	public int a=10;
	private int b=20;
	protected int c=30;
	int d=40;
	
	
	 public void displayPrivate() {
		System.out.println("private :"+ b);
	}
	
}
public class AccessModifiers {
public static void main(String[]args) {
	AccessDemo obj=new AccessDemo();
	System.out.println("public :"+obj.a);
	obj.displayPrivate();
	System.out.println("protected :"+obj.c);
	System.out.println("default :"+obj.d);
	
	
}
}
