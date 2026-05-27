package basicjava;

import java.util.Scanner;

abstract class bank
{
	abstract public void accountdetails();
	abstract public void balance();
	abstract public void withdrawal();
	abstract public void deposit();
	
}


class SBI extends bank
{

	int acnum;
	String acname;
	int bal=10000;
	int wd;
	int depo;
	
	
	Scanner sc=new Scanner(System.in);
	@Override
	public void accountdetails() {
	System.out.println("Enter account number");
	acnum=sc.nextInt();
	System.out.println("Account details is " +acnum   +bal);
		 
	}

	@Override
	public void balance() {
		System.out.println("Final balance" +bal);
		
	}

	@Override
	public void withdrawal() {
		System.out.println("Enter withdrawal amount");
		wd=sc.nextInt();
		bal=bal-wd;
		System.out.println("Current balance" +bal);
	}

	@Override
	public void deposit() {
		System.out.println("Enter amount to be deposited");
		double depo=sc.nextDouble();
		bal+=depo;System.out.println("New balance is" +bal);
		
	}
	
}


public class Banktask {

	public static void main(String[] args) {
		
		SBI ob=new SBI();
		ob.accountdetails();
		ob.balance();
		ob.deposit();
		ob.withdrawal();
	

	}

}
