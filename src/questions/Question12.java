package questions;

import java.util.Scanner;

public class Question12 {

	public static void main(String[] args) {
		// write a program to enter the numbers till the user wants 
		//and at the end it should display the count of positive,negative and zeros entered
        
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many numbers you want to enter");
		int num=sc.nextInt();
		int poscount=0;
		int negcount=0;
		int zerocount=0;
		for(int i=1;i<=num;i++)
		{
			System.out.println("Enter the different numbers"+i+":");
			int n=sc.nextInt();
			if(n>0)
			{
				poscount++;
			}
			else if(n<0)
			{
				negcount++;
			}
			else
			{
				zerocount++;
			}
		}
		System.out.println("Positive count is " +poscount);
		System.out.println("Negative count is " +negcount);
		System.out.println("Zero count is " +zerocount);
	}

}
