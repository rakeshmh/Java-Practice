package test;

public class ArrayTest {

	public static void main(String[] args) {
		
		int [] arr1 = {1,2,3,7774,5,6};
		
		for(int i=0;i<arr1.length;i++)
		{
			System.out.println(arr1[i]);
		}

		String [] str = {"test","engineer","automation","java","api","sql"};
		
		for(int i=0;i<str.length;i++)
		{
			System.out.println(str[i]);
		}
		
		for(String s: str)
		{
			System.out.println(s);
		}
	}

}
