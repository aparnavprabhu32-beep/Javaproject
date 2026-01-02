package arraystring;

import java.util.Scanner;

public class Vowelstringpgm {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s=sc.next();
		char[] c=s.toLowerCase().toCharArray();
		int count=0;
		for(char v:c)
		{
			if(v=='a'||v=='e'||v=='i'||v=='o'||v=='u')
			{
				count++;
			}
		}
		System.out.println("Number of vowels: "+count);
		sc.close();

	}

}
