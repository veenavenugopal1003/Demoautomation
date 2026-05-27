package basicjava;

public class Operators {
	public static void main(String[] args)
	{
		
		//arithmetic opertaors
		int a=20;
		int b=10;
		System.out.println("Value of a+b="+(a+b));
		System.out.println("Value of a-b="+(a-b));
		System.out.println("Value of a*b="+(a*b));
		System.out.println("Value of a/b="+(a/b));
		System.out.println("Value of a%b="+(a%b));
		
		//relational operators
		int x=25;
		int y=30;
		System.out.println("Value of x>y="+(x>y));
		System.out.println("Value of x<y="+(x<y));
		System.out.println("Value of x>=y="+(x>=y));
		System.out.println("Value of x<=y="+(x<=y));
		System.out.println("Value of x==y="+(x==y));
		System.out.println("Value of x!=y="+(x!=y));
		
		//assignment operators
		System.out.println(a+=b); //a=a+b  20+10=30
		System.out.println(a-=b); //a=a-b  30-10=20
		System.out.println(a*=b); //a=a*b  20*10=200
		System.out.println(a/=b); //a=a/b  200/10=20
		
		//logical operators
	//   A B A&&B A||B  !A  !B
    //   1 1   1    1    0   0
	//   1 0   0    1    0   1
	//   0 1   0    1    1   0
	//   0 0   0    0    1   1	
		
	String userName="Abc";
	String passWord="abc123";
	System.out.println((userName=="Abc")&&(passWord=="abc123"));
	System.out.println((userName=="Abc")||(passWord=="abc"));
	System.out.println(!(userName=="abc"));
	
	
	//unary operator    ++  --   pre increment & post increment,pre decrement & post decrement
	int p=4;
	System.out.println(p++);  //4    5
    System.out.println(++p);  //6	 6
	System.out.println(p--);  //6    5
	System.out.println(--p);  //4    4
	
	//ternary operator
	//variable name=condition?expression1:expression2
	int c1=10,c2=20;
	String ss=c1>c2?"c1 is greater":"c2 is greater";
	System.out.println(ss);
	
	
	
	
		
	}
}
