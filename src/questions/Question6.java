package questions;

import java.util.Scanner;

public class Question6 {

	public static void main(String[] args) {
		// write a program that reads a set of integers, and then prints the sum of the even and odd integers.
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numbers ");
		int evensum=0,oddsum=0;
		for(int i=1;i<=6;i++)
		{
			int n1=sc.nextInt();
			if(n1%2==0)
			{
				evensum=evensum+n1;
			}
			else
			{
				oddsum=oddsum+n1;
			}
		}
		System.out.println("Even sum is "+evensum);
		System.out.println("Odd sum is "+oddsum);

	}

}
