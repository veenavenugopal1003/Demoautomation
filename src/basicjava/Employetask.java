package basicjava;

class member

{
String name;
int age;
long phoneno;
String address;
int salary;


	public void printDetails() 
	{
		System.out.println("Name" +name);
		System.out.println("Age" +age);
		System.out.println("Phone number" +phoneno);
		System.out.println("Address" +address);
		System.out.println("Salary" +salary);
	}
}

class employee extends member
{
	String spec;
	}

class manager extends member
{
	String dept;
	}



public class Employetask {

	public static void main(String[] args) {
		
		manager ob1=new manager();
		ob1.name="Veena";
		ob1.age=20;
		ob1.phoneno=9400471789l;
		ob1.address="Ernakulam";
		ob1.salary=50000;
		ob1.printDetails();
		System.out.println("Department" +(ob1.dept="Testing"));
		
		
		employee ob2=new employee();
		ob2.name="Veena";
		ob2.age=20;
		ob2.phoneno=9400471789l;
		ob2.address="Ernakulam";
		ob2.salary=50000;
		ob2.printDetails();
		System.out.println("Specification" +(ob2.spec="IT"));
		}

}
