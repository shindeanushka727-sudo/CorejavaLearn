package basics;

public class Num3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		int a[]= {12,34,56,78,98};

		int max=a[0];

		for(int i=0;i<a.length;i++)

		{

		if(a[i]> max)

		{

		max=a[i];

		}

		}

		System.out.println("Maximum number is "+max);
		
		
		
	}

}
