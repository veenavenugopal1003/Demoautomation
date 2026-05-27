package basicjava;

public class Stringmethod {

	public static void main(String[] args) {
	
		String s="Hello";
		String s1="Feb Batch";
	    String s2="hello";
	    
	    
		//concat()
	    System.out.println(s.concat(s1));
	    
	    //equals()
	    System.out.println(s.equals(s2));
	    System.out.println(s.equalsIgnoreCase(s));
	    
	    //contains()
	    System.out.println(s1.contains("Feb"));
		
	    //toUppercase
	    System.out.println(s2.toUpperCase());
	    
	    //tolowerCase
	    System.out.println(s1.toLowerCase());
	    
	    //length()
	    System.out.println(s2.length());
	    
	    //startswith and endswith
	    System.out.println(s1.startsWith("Feb"));
	    System.out.println(s1.endsWith("Batch"));
	    
	    //trim()
        String s3="      hi";		
	    System.out.println(s3.trim());
		
	    //replace()
	    System.out.println(s1.replace("Feb","March"));
	    
	    //toCharArray()
	    String s4="Testing";
	    char[] c=s4.toCharArray();//T e s t i n g
		for(char temp:c)
		{
			System.out.println(temp);
		}
		
		//split
		String s5="Welcome to Luminar";//Welcome           to          Luminar
		String[] st=s5.split(" ");
		for(String temp1:st)
		{
			System.out.println(temp1);
		}
		
		//substring
		System.out.println(s5.substring(3,5));
		

	}

}

