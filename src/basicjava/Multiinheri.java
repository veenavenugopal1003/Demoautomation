package basicjava;

class Animal {
	public void animalmethod()
{
	System.out.println("Animal Method");
}
}


class dog extends Animal
{
public void dogMethod()
{
	System.out.println("Dog Bark");
}
}


class pup extends dog
{
	public void pupmethod()
	{
		System.out.println("Pup Breed");
	}
}
	
public class Multiinheri {

	public static void main(String[] args) {
		
		pup ob=new pup();
		ob.animalmethod();
		ob.dogMethod();
		ob.pupmethod();
		}
}
