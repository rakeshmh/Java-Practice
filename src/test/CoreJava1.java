package test;

public class CoreJava1 {

	public static void main(String[] args) 
	{
		
		int ip = 1;
		char a = 'a';
		String str1= "rakesh";
	
		System.out.println(ip);
		System.out.println(a);
		System.out.println(str1);
		
		int [] arr = {1,2,3,4,5,6,7,8};
		for(int i= 0; i<=arr.length; i++)
		{
			if(i%2==0)
			{
			System.out.println("Even Numer"+i);
			}
			else
			{
			System.out.println("Odd Numer"+i);	
			}
		}

	}
}
