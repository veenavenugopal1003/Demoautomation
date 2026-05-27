package basicjava;

import java.util.Scanner;

public class Arrays {

	public static void main(String[] args) {
		
		
		Scanner sc=new Scanner(System.in);
//		int[] num=new int[5];
//		num[0]=10;
//		num[1]=20;
//		num[2]=30;
//		num[3]=40;
//		num[4]=50;
//		for(int i=0;i<=4;i++)
//		{
//		System.out.println(num[i]);
//		}
//		
		
		
		
		
		
		
//		System.out.println("Enter the size of array");
//		int arraysize=sc.nextInt();
//		
//		int[] num=new int[arraysize];
//		System.out.println("Enter the elements");
//		for(int i=0;i<arraysize;i++)
//		{
//			num[i]=sc.nextInt();
//		}
//		
//		for(int i=0;i<arraysize;i++)
//		{
//			System.out.println(num[i]);
//		}
		
		
		
		
		
//		System.out.println("Enter the size of array");
//		int fru=sc.nextInt();
//		
//		
//		String[] fruits=new String[fru];
//		System.out.println("Enter the name of fruits");
//		for(int i=0;i<fru;i++)
//		{
//		fruits[i]=sc.next();
//		}
//		for(int i=0; i<fru;i++)
//		{
//		System.out.println(fruits[i]);
//		}
		
		
		
		
//		System.out.println("Enter the size of array");
//		int size=sc.nextInt();
//		int[]students=new int[size];
//		System.out.println("Enter the marks of students");
//		for(int i=0;i<size;i++)
//		{
//		students[i]=sc.nextInt();
//		}
//		
//		int sum=0;
//		for(int i=0;i<size;i++)
//		{
//			sum=sum+students[i];
//		}
//		System.out.println("Sum of marks is " +sum );
//		System.out.println("Average of marks is " +sum/size);
		
		System.out.println("Enter the size of array");
		int size=sc.nextInt();
		int[] num=new int [size];
		System.out.println("Enter the numbers");
		int p=0;
		int n=0;
		int z=0;
		for(int i=0;i<size;i++)
		{
		  num[i]=sc.nextInt();
		
		
		if(num[i]>0)
		{
		p++;
		}
		else if(num[i]<0)
		{
			n++;
		}
		else
		{
			z++;
		}
	      }
		
	System.out.println("Count of positive numbers is " +p);
	System.out.println("Count of negative numbers is " +n);
	System.out.println("Count of zero is " +z);
		
		
		
		
		
		
		
		
	}

}
