package arraystring;

import java.util.Scanner;

public class Question9 {

	public static void main(String[] args) {
		// write a java program to print vowels in a string
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String input=sc.nextLine().toLowerCase(); 
            System.out.print("Vowels in the string: ");
	        for (int i=0; i<input.length();i++) 
	        {
	            char ch=input.charAt(i);
	            if (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') 
	            {
	                System.out.print(ch + " ");
	            }
	        }

	        sc.close();

	}

}
