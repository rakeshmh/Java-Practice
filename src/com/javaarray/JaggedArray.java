epackage com.javaarray;

public class JaggedArray {

	public static void main(String[] args) {
		int b[] []= new int [3][];
		
		b[0] = new int[] {1,2,3};
		b[1] = new int[] {4};
		b[2] = new int[] {5,6,7,8,};
		
		for(int row_index = 0; row_index < b.length; row_index++)
		{
			for( int col_index = 0; col_index < b[row_index].length ; col_index++) {
				System.out.print(b[row_index][col_index]+ " ");
			}
			System.out.println("");
		}

	}
}
