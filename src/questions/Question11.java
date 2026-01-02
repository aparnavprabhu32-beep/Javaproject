package questions;

import java.util.Scanner;

public class Question11 {

	public static void main(String[] args) {
		// write a program that prompts the user to input a positive integer. 
		//It should then output a message indicating whether the number is a prime number
        
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int num=sc.nextInt();
		int count=0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
			count++;
		}
		if(count>2)
		{
			System.out.println("Number is not prime");
		}
		else
		{
			System.out.println("Number is prime");
		}
	}

}
