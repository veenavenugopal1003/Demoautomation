package basicjava;

class TvRemote
{
	public void channelMethod()
	{
	System.out.println("Channel up and down");
	}

public void volumnMethod()
{
System.out.println("Volumn up and down");
}
}

 class SmartTv extends TvRemote
 {
	 public void ottMethod()
	 {
		 System.out.println("Youtube");
	 }
 }

 class TV extends SmartTv
 {
	 public void wifiMethod()
	 {
		 System.out.println("Screencast");
	 }
 }

public class Remoteprgm {

	public static void main(String[] args) {
		
		TV ob=new TV();
		ob.channelMethod();
		ob.volumnMethod();
		ob.ottMethod();
		ob.wifiMethod();
	}

}
