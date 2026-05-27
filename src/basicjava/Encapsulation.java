package basicjava;

class Testing {
	private int stage;
	private String stname;
	
	
	public int getStage() {
		return stage;
	}
	public void setStage(int stage) {
		this.stage = stage;
	}
	public String getStname() {
		return stname;
	}
	public void setStname(String stname) {
		this.stname = stname;
	}
	
	}

public class Encapsulation {

	public static void main(String[] args) {
		Testing ob=new Testing();
		ob.setStage(25);
        ob.setStname("veena");
      
        System.out.println(ob.getStage());
        System.out.println(ob.getStname());
	}

}
