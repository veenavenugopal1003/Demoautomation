package basicjava;

import java.util.Scanner;

public class Scannerprgm {

	public static void main(String[] args) {
		
		
		
		//nextint
        Scanner sc=new Scanner(System.in);
//		 System.out.println("Enter two numbers-");
//		 int a=sc.nextInt();
//		 int b=sc.nextInt();
//		 int sum=a+b;
//		 System.out.println(sum);
//		
		
		//next
//		 System.out.println("Enter first name");
//		 String fname=sc.next();
//		 System.out.println("Enter last name");
//		 String lname=sc.next();
//		 System.out.println("Fullname is"+fname +lname);
//		
		
         //nextline
//         System.out.println("Entercourse name");
//         String cname=sc.nextLine();
//         System.out.println(cname);
         
         //char
//         System.out.println("Enter a string");
//         char c=sc.next().charAt(2);
//         System.out.println(c);
//         


        //calculator
        System.out.println("Enter two numbers");
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println("Enter the operator");
        char o=sc.next().charAt(0);
       
        
        switch(o)
        {
        case '+':System.out.println(x+y);
        break;
        case '-':System.out.println(x-y);
        break;
        case '*':System.out.println(x*y);
        break;
        case '/':System.out.println(x/y);
        }


	}

}
