package basicjava;

class Animals {
	public void animalmethod()
{
	System.out.println("Animal Method");
}
}

class Lion extends Animals
{
public void lionMethod()
{
	System.out.println("Lion Method");
}
}

class Tiger extends Animals
{
public void tigerMethod()
{
	System.out.println("Tiger Method");
}
}


public class HierarchiInheri {

	public static void main(String[] args) {
		Lion ob1=new Lion();
		ob1.animalmethod();
		ob1.lionMethod();
		
		Tiger ob2=new Tiger();
		ob2.animalmethod();
		ob2.tigerMethod();

	}

}
