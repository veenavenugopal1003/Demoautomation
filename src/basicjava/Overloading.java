package basicjava;

public class Overloading {
	
	
	public void add()
	{
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
	}

	
	
	public void add(double a,double b)
	{
		double c=a+b;
		System.out.println(c);
	}
	public static void main(String[] args) {
		
		Overloading ob=new Overloading();
		ob.add();
		ob.add(10,20);
		ob.add(25.5,25.9);
		}

}
