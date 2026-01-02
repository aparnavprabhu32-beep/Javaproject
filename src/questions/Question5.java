package questions;

import java.util.Scanner;

public class Question5 {

	public static void main(String[] args) {
		// write a program that prompts the user to input an integer and then outputs the number with the digits reversed.
		//For example,if the input is 12345, the output should be 54321
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		int reminder;
		int reverse=0;
		
		while(n>0)
		{
			reminder=n%10;
			reverse=reverse*10+reminder;
			n=n/10;
		}
		System.out.println("Reversed value is "+reverse);
	}

}
