package basicjava;

//create a class bank with account number,holder,balance
//create parameterized constructor to assign values to all three
//write a method to display the details,create multiple account details,print the details of all

public class Bank {
	
	int acnum;
	String hol;
	int bal;
	
	public Bank(int acnum,String hol,int bal)
	{
		this.acnum=acnum;
		this.hol=hol;
		this.bal=bal;
	}

	public void display()
	{
	System.out.println("account number is " +acnum);
	System.out.println("holder name is " +hol);
	System.out.println("balance is" +bal);
	}
	
	
	public static void main(String[] args)
	{
		Bank account1=new Bank(123456789,"Veena",20000);
		account1.display();
	}
	
	
	
}
