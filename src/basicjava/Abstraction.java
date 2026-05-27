package basicjava;

abstract class cars
{
	abstract public void speedlimit();
	public void mileage()
	{
		System.out.println("Cars mileage");
	}
}

class BMW extends cars
{

	@Override
	public void speedlimit() 
	{
	System.out.println("BMW speed limit");	
		
	}
	
}


class audi extends cars
{

	@Override
	public void speedlimit()
	{
		System.out.println("Audi speed limit");
		
	}
	
}


public class Abstraction {

	public static void main(String[] args) {
		
 BMW ob1=new BMW();
 audi ob2=new audi();
 ob1.mileage();
 ob1.speedlimit();
 ob2.mileage();
 ob2.speedlimit();
		
	}

}
