package arraystring;

import java.util.Scanner;

public class Reversestring {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.nextLine();
		String reversed="";
		for(int i=s.length()-1;i>=0;i--)
		{
			reversed=reversed+s.charAt(i);
		}
		System.out.println("Reversed string: "+reversed);
		if(s.equals(reversed))
		{
			System.out.println(s +" is a palindrome");
		}
		else
		{
			System.out.println(s +" is not a palindrome");
		}
		sc.close();
	}

}
