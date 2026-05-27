package basicjava;


class parent{
	int age;
	String name; 
	
	public void parentmethod()
{
	System.out.println("Job");
}
}

class child extends parent {
	int quali;
	public void childmethod()
	{
		System.out.println("Degree");
	}
}

public class SingleInheri {

public static void main(String[] args) {
child ob=new child();
ob.childmethod();
ob.parentmethod();

	}

}
