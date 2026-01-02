package arraystring;

import java.util.Scanner;

public class Question6 {

	public static void main(String[] args) {
		// write a java program to count the number of even and odd elements in a given array of integers
		int[] ar=new int[7];
		int evencount=0;
		int oddcount=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the numbers");
		for(int i=0;i<7;i++)
		{
			ar[i]=sc.nextInt();
		}
		for(int i=0;i<7;i++)
		{
			if(ar[i]%2==0)
			{
				evencount++;
			}
			else
			{
				oddcount++;
			}
		}
		System.out.println("Evencount="+evencount);
        System.out.println("Oddcount="+oddcount);
	}

}
