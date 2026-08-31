package basics;

import java.util.Arrays;
import java.util.Scanner;

public class Prac1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Core ava");
		
		
		int a[]= {12,3,4,5,6,78,8,9,67,34,78};
		
		System.out.println("lengt :- "+a.length);
		
		for(int i=0; i<a.length;i++)
		{
			System.out.println("Position "+i+"value "+a[i]);
			
		}
		
		System.out.println("enter te length");
		
		int h =sc.nextInt();
		
		
		
		int  b[]=new int[h];
		{
		System.out.println("enter any "+h+" values:- ");
		}
		for(int i=0; i<b.length;i++)
		{
			b[i]=sc.nextInt();
		}
		
			
		System.out.println(Arrays.toString(b));
	}

}
