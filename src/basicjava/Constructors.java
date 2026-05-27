package basicjava;

public class Constructors {
	
	
	int stId;
	String stName;
	public Constructors(int stId,String stName)
	{
		this.stId=stId;
		this.stName=stName;
	}
	public void printdetails()
	{
		System.out.println(stId+stName);
	}

	public static void main(String[] args) {
		
	Constructors ob1=new Constructors(101,"abc");
	ob1.printdetails();
	Constructors ob2=new Constructors(102,"def");
	ob2.printdetails();
	
	}
		

		
		
	}


