package basics;

import java.util.Scanner;

public class tringemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);

		//String is non primitive datatype

		// max length is 2'32-2

		String a="have a good day";

		String b="Have a Good Day";
		
		for(int i=0; i<b.length();i++)

		{

		System.out.println("Position "+i+" Value "+a.charAt(i));

		}
		
		
		

		if(a.equals(b))

		{

		System.out.println("Match Found");

		}

		else

		{ System.out.println("Match Not Found..");

		}

		if(a.equalsIgnoreCase(b))

		{

		System.out.println("Match Found");

		}

		else

		{

		System.out.println("Match Not Found..");

		}

		System.out.println("Enter your name:- ");
		
        String n=sc.nextLine();

      //next() is predefined method of Scanner class

      //it is used to store only first single word inside the variable

      //nextLine() is predefined method of Scanner class

      //it is used to store multiple words and paragraph inside the variable

      System.out.println("Welcome "+n);
      System.out.println("Welcome "+n);

      String str="Job placements at Mumbai";

      System.out.println(str.replace("Mumbai", "Pune"));

      String str1="       Core java with Automation";

      //replace() is predefined method of String

      //it is used to replace old data with the new data

      //trim is predefined method of String

      //it is used to remove extra space given at the start fr

      
      System.out.println(str1.trim());
      
       
      
      
	}
	
	

}
