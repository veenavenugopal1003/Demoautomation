package basicjava;

import java.util.Scanner;

public class Task {

	public static void main(String[] args) {
		
		//Question 1
		int num=12;
		System.out.println(num++);//12 13
		System.out.println(++num);//14 14
		System.out.println(num--);//14 13
		System.out.println(--num);//12 12
		
		//Question 2
		int a=1000;
		int b=570;
		System.out.println(a>b);//true
		System.out.println(a<b);//false
		System.out.println(a==b);//false
		System.out.println(a!=b);//true
		
		//Question 3
		for(int m=1;m<=10;m++)
		{
			System.out.println(m*6);
		}
		
		//Question 4
		int sum=0;
		for(int j=1;j<=10;j++)//1
		{
			sum=sum+j;
		}
		System.out.println(sum);
		
		//Question 5
		int nu=12345;
		int rev=0;
		int d=0;
		while(nu>0)
		{
			d=nu%10;
			rev=rev*10+d;
			nu=nu/10;
			}
		System.out.println("Reversed number is " +rev);
		
		//Question 6
		
		
		
		
		
		
		 
		
		//Question 7
		
		
		
		
		
		
		
		//Question 8
		
		
		
		
		//Question 9
		for(char ch='a';ch<='z';ch++)
		{
			System.out.println(ch);
		}
		
		//Question 10
		int n=153;
		int temp=n;//153
		int s=0;
		int rem=0;
		while(n>0) //153
		{
			rem=n%10;//153%10=3 5 1
			s=s+rem*rem*rem;//0+3*3*3=27 27+125=152 152+1=153
			n=n/10;//153/10=15 15/10=1 0
			}
		if(s==temp) {
		System.out.println("ENTERED NUMBER IS ARMSTRONG NUMBER");
		}
		else {
			System.out.println("ENTERED NUMBER IS NOT AN ARMSTRONG NUMBER");
		}
		
		//Question 11
		
		//Question 12
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
