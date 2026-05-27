package basicjava;

import java.util.Scanner;

public class Vowels {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string");
		String s=sc.nextLine();
		int vowelcount=0;
		char[] c=s.toCharArray();
		for(char temp:c)
		{
			if(temp=='a'||temp=='e'||temp=='i'||temp=='o'||temp=='u')
					{
				vowelcount++;
					}
		}
		System.out.println("Vowel count in entered string is " +vowelcount);

		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	

}
