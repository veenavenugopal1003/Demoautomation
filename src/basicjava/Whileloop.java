package basicjava;

public class Whileloop {
	
	public static void main(String[] args) {

		int i=1;
		while(i<=10)
		{
		System.out.println(i);
		i++;
		}
		
		
		//count number of digits in a number
		int j=1234;
		int num=0;
		while(j>0)//1234 123 12 1
		{
				j=j/10;//1234/10=123 12 1 0
		        num++;//0+1=1 2 3 4
		}	
		System.out.println(num);

	
		//ARMSTRONG NUMBER 153=1*1*1 + 5*5*5 +3*3*3 =153
		int n=153;
		int temp=n;//153
		int sum=0;
		int rem=0;
		while(n>0) //153
		{
			rem=n%10;//153%10=3 5 1
			sum=sum+rem*rem*rem;//0+3*3*3=27 27+125=152 152+1=153
			n=n/10;//153/10=15 15/10=1 0
			}
		if(sum==temp) {
		System.out.println("ENTERED NUMBER IS ARMSTRONG NUMBER");
		}
		else {
			System.out.println("ENTERED NUMBER IS NOT AN ARMSTRONG NUMBER");
		}
		
	
		//REVERSE A NUMBER
		int nu=4356;
		int rev=0;
		int d=0;
		while(nu>0)//4356  435 43 4 0
		{
			d=nu%10;//6 5 3 4
			rev=rev*10+d;//6 60+5=65 650+3=653 6530+4=6534
			nu=nu/10;//435  43 4 0
			}
		System.out.println("Reversed number is " +rev);
		
	
	
	}
}