package basicjava;

public class Methods {

//	public static void main(String[] args) 
//	   {
//		Methods ob=new Methods();
//		ob.add();
//		ob.sub(100,25);
//		System.out.println(ob.mul());
//		System.out.println(ob.div(100,50));
//		}
//	
//
//    //methods without return type and without parameters
//	public void add()
//	{
//		int a=10,b=20;
//		int c=a+b;
//		System.out.println(c);
//	}
//	
//
//	//methods without return type and with parameters
//     public void sub(int a,int b)
//     {
//    	 int c= a-b;
//    	 System.out.println(c);
//     }
//
//     
//     //methods with return type and without parameters
//     public int mul()
//     {
//    	 int a=10,b=20;
//    	 int c=a*b;
//    	 return c;
//     }
//     
//     
//     //methods with return type and with parameters
//     public double div(int a,int b)
//     {
//    	 double c=a/b;
//    	 return c;
//     }
	
	 //area of circle 3.14*r*r

	//triangle=0.5*b*h
     //rectangle=l*b
     //square=a*a
	
	
	   public static void main(String[] args) 
 {
		   Methods ob=new Methods();
		   ob.circle();
		   ob.triangle(20,30);
		   System.out.println(ob.rectangle());
		   System.out.println(ob.square(5));
 }
	
	   //without rt & without para
	   public void circle()
	   {
	double r=5;
	double a=3.14*r*r;
	System.out.println(a);
	}
	
	   //without rt & with para
	   public void triangle(double b,double h)
	   {
		 double ar=0.5*b*h;
		 System.out.println(ar);
	   }
	   
	   //with rt & without para
	   public double rectangle()
	   {
		   double l=50;
		   double br=25;
		   double are=l*br;
		   return are;
	   }
	   
	   //with rt & with para
	   public double square(int s)
	   {
		 int area=s*s;
		 return area; 
	   }
	   }
