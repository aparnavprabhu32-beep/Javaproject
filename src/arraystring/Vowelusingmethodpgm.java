package arraystring;

import java.util.Scanner;

public class Vowelusingmethodpgm {

	public static void main(String[] args) {
	
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter a string: ");
		 String str=sc.nextLine();
		 Vowelusingmethodpgm ob=new Vowelusingmethodpgm();
		 int vowelcount=ob.vowels(str);
		 System.out.println("Number of vowels: "+vowelcount);

	}
	public int vowels(String v)
	{
		int count=0;
		v=v.toLowerCase();
		for (int i=0;i<v.length();i++)
		{
			char ch=v.charAt(i);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			{
				count++;
			}
		}
		return count;
	}

}
