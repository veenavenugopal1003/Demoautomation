package basicjava;

public class Nestedfor {

	public static void main(String[] args) {
	
		for(int i=1;i<=3;i++) {
         for(int j=1;j<=3;j++) 
         {
		System.out.print("* ");
		}
         System.out.println();

}
		for(int q=1;q<=3;q++)
		{
		for(int j=1;j<=q;j++) {
			System.out.print("* ");
			}
		System.out.println();
		
		
}
		//1
		//2 3
		//4 5 6
		int num=1;
		for(int i=1;i<=3;i++) 
		{
			for(int j=1;j<=i;j++)
				
			{
				System.out.print(num + " ");
				num++;
			}
			System.out.println();
			
		}
		
		
}
}
