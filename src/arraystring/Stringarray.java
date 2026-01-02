package arraystring;

import java.util.Scanner;

public class Stringarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter array size");
		int size=sc.nextInt();
		String[] ar=new String[size];
		System.out.println("Enter the strings");
		for(int i=0;i<size;i++)
		{
			ar[i]=sc.next();
		}
		System.out.println("Entered strings are ");
		for(int i=0;i<size;i++)
		{
			System.out.println(ar[i]);
		}
		
	}

}
