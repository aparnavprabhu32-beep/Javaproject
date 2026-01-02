package arraystring;

import java.util.Scanner;

public class Question4 {

	public static void main(String[] args) {
		// java program to find largest element in an array
		int[] ar=new int[6];
		System.out.println("Enter the numbers");
		Scanner sc=new Scanner(System.in);
		
		for(int i=0;i<6;i++)
		{
			ar[i]=sc.nextInt();
		}
		int large=ar[0];
		for(int i=0;i<6;i++)
		{
			if(large<ar[i])
			{
				large=ar[i];
			}
		}
        System.out.println("Largest element: "+large);
	}

}
