package basicjava;

public class Objects {
	
	int empId;
	String empname;
	String empdesig; //instance variables
	
	public void printdetails()
	{
	System.out.println(empId);
    System.out.println(empname);    
    System.out.println(empdesig);
	}
	
	
	
	public void concatnamedesig()
	{
		System.out.println(empname+" "+empdesig);
	}
	public static void main(String[] args) 
	{
	
	Objects emp1=new Objects(); //constructor
	emp1.empId=101;
	emp1.empname="Veena";
	emp1.empdesig="Test Engineer";
	emp1.printdetails();
	emp1.concatnamedesig();
	
	
	Objects emp2=new Objects();
	emp2.empId=102;
	emp2.empname="Veda";
	emp2.empdesig="Developer";
	emp2.printdetails();
    emp2.concatnamedesig();
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
}
