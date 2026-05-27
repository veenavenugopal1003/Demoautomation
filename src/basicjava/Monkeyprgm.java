package basicjava;

//create a class monkey with jump and bite method.
//create another class human with speak method which inherits the monkey class and 
//extends basic animal with eat and sleep method

class Basicanimal
{
public void eatMethod()
{
	System.out.println("Eat Method");
}
public void sleepMethod()
{
	System.out.println("Sleep Method");
}
}


class Monkey extends Basicanimal
{
	public void jumpMethod()
	{
		System.out.println("Jump Method");
	}
	public void biteMethod()
	{
		System.out.println("Bite Method");
	}
	
}


class Human extends Monkey
{
	public void speakMethod()
	{
		System.out.println("Speak Method");
	}
}


public class Monkeyprgm {

	public static void main(String[] args) {
		
		Human ob=new Human();
		ob.eatMethod();
		ob.biteMethod();
		ob.jumpMethod();
		ob.speakMethod();
		ob.sleepMethod();
	

	}

}
