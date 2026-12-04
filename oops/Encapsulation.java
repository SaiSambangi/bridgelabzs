package oops;


class Account{
	private double balance;
	
	public void setBalance(double balance) {
		if(balance >0) {
			this.balance=balance;
		}
	}
	 public double getBalance() {
		 return balance;
	 }
	 
}




public class Encapsulation {
public static void main(String[]args) {
	Account obj=new Account();
	obj.setBalance(5000);
	System.out.println(obj.getBalance());
}
}
