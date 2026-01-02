package controlstatements;

import java.util.Scanner;

public class Scannerpgm {

	public static void main(String[] args) {
		
		System.out.println("enter a number");
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		System.out.println("number="+n1);
		
		System.out.println("enter a string");
		String s=sc.next();
		System.out.println("string="+s);
		
		System.out.println("enter a character");
		char c=sc.next().charAt(0);
		System.out.println("character="+c);
				
				

	}

}
