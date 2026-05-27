package basicjava;

class parents
{
	public void job()
	{
		System.out.println("Doctor");
	}
}


class son extends parents
{
	@Override
	public void job()
	{
		System.out.println("Engineer");
		super.job();
		
	}
}

public class Overridding {

	public static void main(String[] args) {
		
son ob=new son();
ob.job();
	}

}
