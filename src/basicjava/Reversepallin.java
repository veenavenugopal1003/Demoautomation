package basicjava;

import java.util.Scanner;

public class Reversepallin {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String s=sc.nextLine(); 
		int leng=s.length();
		String rev="";
		for(int i=leng-1;i>=0;i--)//4 3 2 1 `
		{
	rev=rev+s.charAt(i);//ol oll olle olleh
		}
		System.out.println("Reversed string is "+rev);
if(s.equals(rev))
{
	System.out.println("Entered string is pallindrome");
}
else
{
	System.out.println("Entered string is not pallindrome");
}
	
		
		
		
		
		
		
	}

}
