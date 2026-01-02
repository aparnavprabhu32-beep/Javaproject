package questions;

import java.util.Scanner;

public class Question3 {

	public static void main(String[] args) {
		// write a program that prompts the user to input an integer and print multiplication table of that integer
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an integer: ");
		int num=sc.nextInt();
		System.out.println("Multiplication table of "+num+ ":");
		for(int i=1;i<=10;i++)
		{
			System.out.println(num+ "*" +i+ "="+(num*i));
		}
		
		

	}

}
