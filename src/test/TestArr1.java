package test;

public class TestArr1 {	    
	    
public static void main (String[] args) {
        
        int [] arr = {1,2,3,4,5};
        
        int arl = arr.length;
         System.out.println(arr[0]);
         System.out.println(arr[arl-1]);
         
         for(int i = arl - 1; i >= 0; i--)
         {
              System.out.println(arr[i]);
         }
    
    }

}