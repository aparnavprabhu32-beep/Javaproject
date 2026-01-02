package questions;

import java.util.Scanner;

public class Question8 {

	public static void main(String[] args) {
		// write a program to take 10 integers from keyboard using loop and print their average value on the screen

		Scanner sc=new Scanner(System.in);
		int sum=0;
		int num;
		for(int i=1;i<=10;i++)
		{
			System.out.print("enter number "+i+": ");
			num=sc.nextInt();
			sum+=num;
		}
		double average= sum/10.0;
		System.out.println("average value is "+average);
		
	}

}
