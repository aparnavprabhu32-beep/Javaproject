package questions;

import java.util.Scanner;

public class Question7 {

	public static void main(String[] args) {
		// write a program to print fibonacci series of n terms where n is input by user: 0 1 1 2 3 5 8 13 24...
		
		int n,first=0,second=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter how many terms you want in the sequence :");
		n=sc.nextInt();
		System.out.println("Fibonacci series are ");
		for(int i=0;i<=n;i++)
		{
			System.out.print(first + " ");
			int next=first+second;
			first=second;
			second=next;
		}
			
	}

}
