package questions;

import java.util.Scanner;

public class Question10 {

	public static void main(String[] args) {
		// write a program to check a 3 digit number is armstrong or not 153=1^3+5^3+3^3=153
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		while(n>0)
		{
			int rem=n%10;
			sum=sum+rem*rem*rem;
			n=n/10;
		}
		System.out.println("sum= "+sum);
		if(temp==sum)
		{
			System.out.println("Number is Armstrong");
		}
		else
		{
			System.out.println("Number is not Armstrong");
		}

	}

}
